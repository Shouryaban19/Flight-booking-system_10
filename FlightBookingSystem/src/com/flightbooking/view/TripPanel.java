package com.flightbooking.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class TripPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	private JTextField ticketNumberField;
	private JButton searchButton;
	private JTextArea resultArea;
	private JButton cancelButton;

	public TripPanel() {
		setLayout(new BorderLayout(10, 10));

		JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		searchPanel.add(new JLabel("Enter Ticket Number:"));
		ticketNumberField = new JTextField(15);
		searchPanel.add(ticketNumberField);
		searchButton = new JButton("Search");
		searchPanel.add(searchButton);

		resultArea = new JTextArea(10, 50);
		resultArea.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(resultArea);

		cancelButton = new JButton("Cancel Ticket");
		cancelButton.setEnabled(false);
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		buttonPanel.add(cancelButton);

		add(searchPanel, BorderLayout.NORTH);
		add(scrollPane, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
	}

	public String getTicketNumber() {
		return ticketNumberField.getText();
	}

	public JButton getSearchButton() {
		return searchButton;
	}

	public JButton getCancelButton() {
		return cancelButton;
	}

	public void displayTripDetails(String details) {
		resultArea.setText(details);
		cancelButton.setEnabled(true);
	}

	public void clearDisplay() {
		resultArea.setText("");
		ticketNumberField.setText("");
		cancelButton.setEnabled(false);
	}

	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message);
	}
}