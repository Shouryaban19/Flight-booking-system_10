package com.flightbooking.view;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

public class MainFrame extends JFrame {
	private static final long serialVersionUID = 1L;
	private JTabbedPane tabbedPane;
	private BookingPanel bookingPanel;
	private TripPanel tripPanel;

	public MainFrame() {
		setTitle("Flight Booking System");
		setSize(800, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		tabbedPane = new JTabbedPane();

		bookingPanel = new BookingPanel();
		tripPanel = new TripPanel();

		tabbedPane.addTab("Book Ticket", bookingPanel);
		tabbedPane.addTab("Upcoming Trip", tripPanel);

		add(tabbedPane);
	}

	public BookingPanel getBookingPanel() {
		return bookingPanel;
	}

	public TripPanel getTripPanel() {
		return tripPanel;
	}
}