package com.flightbooking.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;

import com.flightbooking.dao.BookingDAO;
import com.flightbooking.dao.FlightDAO;
import com.flightbooking.model.Booking;
import com.flightbooking.model.Flight;
import com.flightbooking.view.TripPanel;

public class TripController {
	private TripPanel tripPanel;
	private BookingDAO bookingDAO;
	private FlightDAO flightDAO;

	public TripController(TripPanel tripPanel) {
		this.tripPanel = tripPanel;
		this.bookingDAO = new BookingDAO();
		this.flightDAO = new FlightDAO();

		initializeListeners();
	}

	private void initializeListeners() {
		tripPanel.getSearchButton().addActionListener(new SearchButtonListener());
		tripPanel.getCancelButton().addActionListener(new CancelButtonListener());
	}

	private class SearchButtonListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			String ticketNumber = tripPanel.getTicketNumber();

			if (ticketNumber.length() != 6) {
				tripPanel.showMessage("Ticket number must be 6 characters long");
				return;
			}

			Booking booking = bookingDAO.getBookingByTicketNumber(ticketNumber);

			if (booking == null) {
				tripPanel.showMessage("No booking found with ticket number: " + ticketNumber);
				return;
			}

			Flight flight = flightDAO.getFlightById(booking.getFlightId());
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");

			String details = "Ticket Number: " + booking.getTicketNumber() + "\n" + "Passenger Name: "
					+ booking.getPassengerName() + "\n" + "Flight: " + flight.getFlightName() + " ("
					+ flight.getFlightId() + ")\n" + "Route: " + flight.getSourceCity() + " to "
					+ flight.getDestinationCity() + "\n" + "Departure: " + flight.getDepartureTime() + "\n"
					+ "Arrival: " + flight.getArrivalTime() + "\n" + "Journey Date: "
					+ sdf.format(booking.getJourneyDate()) + "\n" + "Booking Date: "
					+ timeFormat.format(booking.getBookingDate()) + "\n" + "Status: " + booking.getStatus();

			tripPanel.displayTripDetails(details);
		}
	}

	private class CancelButtonListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			String ticketNumber = tripPanel.getTicketNumber();
			boolean cancelled = bookingDAO.cancelBooking(ticketNumber);

			if (cancelled) {
				tripPanel.showMessage("Ticket Cancellation successful");
				tripPanel.clearDisplay();
			} else {
				tripPanel.showMessage("Cancellation failed. Please try again.");
			}
		}
	}
}