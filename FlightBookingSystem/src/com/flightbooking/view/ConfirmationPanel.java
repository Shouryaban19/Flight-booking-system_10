package com.flightbooking.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ConfirmationPanel extends JPanel {
	private JLabel ticketNumberLabel;
	private JLabel flightDetailsLabel;
	private JLabel journeyDateLabel;
	private JLabel departureTimeLabel;
	private JButton backButton;

	public ConfirmationPanel() {
		setLayout(new BorderLayout(10, 10));

		JPanel detailsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
		detailsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		ticketNumberLabel = new JLabel("Ticket Number: ");
		flightDetailsLabel = new JLabel("Flight: ");
		journeyDateLabel = new JLabel("Journey Date: ");
		departureTimeLabel = new JLabel("Departure Time: ");

		detailsPanel.add(ticketNumberLabel);
		detailsPanel.add(flightDetailsLabel);
		detailsPanel.add(journeyDateLabel);
		detailsPanel.add(departureTimeLabel);

		backButton = new JButton("Back to Search");

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		buttonPanel.add(backButton);

		add(detailsPanel, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
	}

	public void setTicketDetails(String ticketNumber, String flightDetails, String journeyDate, String departureTime) {
		ticketNumberLabel.setText("Ticket Number: " + ticketNumber);
		flightDetailsLabel.setText("Flight: " + flightDetails);
		journeyDateLabel.setText("Journey Date: " + journeyDate);
		departureTimeLabel.setText("Departure Time: " + departureTime);
	}

	public JButton getBackButton() {
		return backButton;
	}
}