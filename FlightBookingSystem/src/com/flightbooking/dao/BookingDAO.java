package com.flightbooking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import com.flightbooking.model.Booking;

public class BookingDAO {
	public String generateTicketNumber() {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		StringBuilder ticketNumber = new StringBuilder();

		for (int i = 0; i < 6; i++) {
			int index = (int) (Math.random() * chars.length());
			ticketNumber.append(chars.charAt(index));
		}
		return ticketNumber.toString();
	}

	public boolean createBooking(String flightId, Date journeyDate) {
		String ticketNumber = generateTicketNumber();
		String sql = "INSERT INTO bookings (ticket_number, flight_id, journey_date) VALUES (?, ?, ?)";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, ticketNumber);
			stmt.setString(2, flightId);
			stmt.setDate(3, new java.sql.Date(journeyDate.getTime()));

			int rowsAffected = stmt.executeUpdate();
			return rowsAffected > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public Booking getBookingByTicketNumber(String ticketNumber) {
		String sql = "SELECT b.*, f.flight_name, f.departure_time, f.arrival_time, f.source_city, f.destination_city "
				+ "FROM bookings b JOIN flights f ON b.flight_id = f.flight_id " + "WHERE b.ticket_number = ?";
		Booking booking = null;

		try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, ticketNumber);
			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				booking = new Booking(rs.getString("ticket_number"), rs.getString("flight_id"),
						rs.getString("passenger_name"), rs.getDate("journey_date"), rs.getTimestamp("booking_date"),
						rs.getString("status"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return booking;
	}

	public boolean cancelBooking(String ticketNumber) {
		String sql = "UPDATE bookings SET status = 'CANCELLED' WHERE ticket_number = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, ticketNumber);
			int rowsAffected = stmt.executeUpdate();
			return rowsAffected > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}