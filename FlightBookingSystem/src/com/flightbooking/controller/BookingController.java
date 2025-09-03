package com.flightbooking.controller;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import com.flightbooking.dao.BookingDAO;
import com.flightbooking.dao.FlightDAO;
import com.flightbooking.model.Flight;
import com.flightbooking.view.BookingPanel;

public class BookingController {
	private BookingPanel bookingPanel;
	private FlightDAO flightDAO;
	private BookingDAO bookingDAO;
	private List<Flight> currentFlights;
	private Date selectedDate;

	public BookingController(BookingPanel bookingPanel) {
		this.bookingPanel = bookingPanel;
		this.flightDAO = new FlightDAO();
		this.bookingDAO = new BookingDAO();

		initializeListeners();
	}

	private void initializeListeners() {
		bookingPanel.addSearchButtonListener(new SearchButtonListener());
		bookingPanel.addBackButtonListener(new BackButtonListener());
	}

	private class SearchButtonListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			try {
				String fromCity = bookingPanel.getFlightSearchPanel().getFromCity();
				String toCity = bookingPanel.getFlightSearchPanel().getToCity();
				String dateText = bookingPanel.getFlightSearchPanel().getDateText();

				if (fromCity.equals(toCity)) {
					bookingPanel.getFlightSearchPanel().showError("Source and destination cannot be same");
					return;
				}

				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				java.util.Date utilDate = sdf.parse(dateText);
				selectedDate = new Date(utilDate.getTime());

				currentFlights = flightDAO.searchFlights(fromCity, toCity, selectedDate);

				if (currentFlights.isEmpty()) {
					bookingPanel.getFlightSearchPanel()
							.showError("No flights available for the selected route and date");
					return;
				}

				displayFlights(currentFlights);
			} catch (Exception ex) {
				bookingPanel.getFlightSearchPanel().showError("Invalid date format. Please use YYYY-MM-DD");
			}
		}
	}

	private void displayFlights(List<Flight> flights) {
		JPanel resultsPanel = new JPanel(new GridLayout(0, 1, 5, 5));
		resultsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		for (Flight flight : flights) {
			JPanel flightPanel = new JPanel(new BorderLayout());
			flightPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

			JLabel flightLabel = new JLabel("<html><b>" + flight.getFlightName() + " (" + flight.getFlightId()
					+ ")</b><br>" + "Departure: " + flight.getDepartureTime() + " | Arrival: " + flight.getArrivalTime()
					+ "<br>" + "Price: ₹" + flight.getPrice() + " | Seats: " + flight.getAvailableSeats() + "</html>");

			JButton bookButton = new JButton("Book Ticket");
			bookButton.addActionListener(e -> bookFlight(flight));

			flightPanel.add(flightLabel, BorderLayout.CENTER);
			flightPanel.add(bookButton, BorderLayout.EAST);

			resultsPanel.add(flightPanel);
		}

		JScrollPane scrollPane = new JScrollPane(resultsPanel);
		bookingPanel.getFlightSearchPanel().removeAll();
		bookingPanel.getFlightSearchPanel().setLayout(new BorderLayout());
		bookingPanel.getFlightSearchPanel().add(scrollPane, BorderLayout.CENTER);
		bookingPanel.getFlightSearchPanel().revalidate();
		bookingPanel.getFlightSearchPanel().repaint();
	}

	private void bookFlight(Flight flight) {
		boolean bookingSuccess = bookingDAO.createBooking(flight.getFlightId(), selectedDate);

		if (bookingSuccess) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String journeyDate = sdf.format(selectedDate);

			bookingPanel.getConfirmationPanel().setTicketDetails(
					bookingDAO.generateTicketNumber(), flight.getFlightName() + " (" + flight.getFlightId() + ") "
							+ flight.getSourceCity() + " to " + flight.getDestinationCity(),
					journeyDate, flight.getDepartureTime());

			bookingPanel.showConfirmationPanel();
		} else {
			JOptionPane.showMessageDialog(bookingPanel, "Booking failed. Please try again.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private class BackButtonListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			bookingPanel.showSearchPanel();
		}
	}
}