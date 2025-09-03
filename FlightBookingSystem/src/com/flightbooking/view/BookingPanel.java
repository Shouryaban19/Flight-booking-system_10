package com.flightbooking.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.event.ActionListener;

import javax.swing.JPanel;

public class BookingPanel extends JPanel {
	private CardLayout cardLayout;
	private JPanel cardPanel;
	private FlightSearchPanel flightSearchPanel;
	private ConfirmationPanel confirmationPanel;

	public BookingPanel() {
		cardLayout = new CardLayout();
		cardPanel = new JPanel(cardLayout);

		flightSearchPanel = new FlightSearchPanel();
		confirmationPanel = new ConfirmationPanel();

		cardPanel.add(flightSearchPanel, "SEARCH");
		cardPanel.add(confirmationPanel, "CONFIRMATION");

		setLayout(new BorderLayout());
		add(cardPanel, BorderLayout.CENTER);
	}

	public void showSearchPanel() {
		cardLayout.show(cardPanel, "SEARCH");
	}

	public void showConfirmationPanel() {
		cardLayout.show(cardPanel, "CONFIRMATION");
	}

	public FlightSearchPanel getFlightSearchPanel() {
		return flightSearchPanel;
	}

	public ConfirmationPanel getConfirmationPanel() {
		return confirmationPanel;
	}

	public void addSearchButtonListener(ActionListener listener) {
		flightSearchPanel.getSearchButton().addActionListener(listener);
	}

	public void addBackButtonListener(ActionListener listener) {
		flightSearchPanel.getBackButton().addActionListener(listener);
	}
}