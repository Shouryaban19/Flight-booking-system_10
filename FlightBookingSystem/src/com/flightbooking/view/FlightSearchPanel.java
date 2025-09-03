package com.flightbooking.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FlightSearchPanel extends JPanel {
	private JComboBox<String> fromComboBox;
	private JComboBox<String> toComboBox;
	private JTextField dateField;
	private JButton searchButton;
	private JButton backButton;

	public FlightSearchPanel() {
		setLayout(new BorderLayout(10, 10));

		// Top panel with search fields
		JPanel searchPanel = new JPanel(new GridLayout(4, 2, 10, 10));
		searchPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		String[] cities = { "Delhi", "Mumbai", "Bangalore", "Chennai", "Hyderabad", "Kolkata", "Pune", "Ahmedabad",
				"Jaipur", "Lucknow" };

		searchPanel.add(new JLabel("From:"));
		fromComboBox = new JComboBox<>(cities);
		searchPanel.add(fromComboBox);

		searchPanel.add(new JLabel("To:"));
		toComboBox = new JComboBox<>(cities);
		searchPanel.add(toComboBox);

		searchPanel.add(new JLabel("Date (YYYY-MM-DD):"));
		dateField = new JTextField();
		searchPanel.add(dateField);

		searchButton = new JButton("Search Flights");
		backButton = new JButton("Back");

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		buttonPanel.add(backButton);
		buttonPanel.add(searchButton);

		add(searchPanel, BorderLayout.NORTH);
		add(buttonPanel, BorderLayout.SOUTH);
	}

	public String getFromCity() {
		return (String) fromComboBox.getSelectedItem();
	}

	public String getToCity() {
		return (String) toComboBox.getSelectedItem();
	}

	public String getDateText() {
		return dateField.getText();
	}

	public JButton getSearchButton() {
		return searchButton;
	}

	public JButton getBackButton() {
		return backButton;
	}

	public void showError(String message) {
		JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
	}
}