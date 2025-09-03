package com.flightbooking.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.flightbooking.model.Flight;

public class FlightDAO {
	public List<Flight> searchFlights(String source, String destination, Date date) {
		List<Flight> flights = new ArrayList<>();
		String sql = "SELECT * FROM flights WHERE source_city = ? AND destination_city = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, source);
			stmt.setString(2, destination);

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Flight flight = new Flight(rs.getString("flight_id"), rs.getString("flight_name"),
						rs.getString("source_city"), rs.getString("destination_city"), rs.getString("departure_time"),
						rs.getString("arrival_time"), rs.getDouble("price"), rs.getInt("available_seats"));
				flights.add(flight);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flights;
	}

	public Flight getFlightById(String flightId) {
		String sql = "SELECT * FROM flights WHERE flight_id = ?";
		Flight flight = null;

		try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, flightId);
			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				flight = new Flight(rs.getString("flight_id"), rs.getString("flight_name"), rs.getString("source_city"),
						rs.getString("destination_city"), rs.getString("departure_time"), rs.getString("arrival_time"),
						rs.getDouble("price"), rs.getInt("available_seats"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flight;
	}
}