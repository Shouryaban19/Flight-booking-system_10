package com.flightbooking;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.flightbooking.view.LoginFrame;

public class App {
	public static void main(String[] args) {
		try {
			// Set look and feel to system default
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			e.printStackTrace();
		}

		SwingUtilities.invokeLater(() -> {
			LoginFrame loginFrame = new LoginFrame();
			loginFrame.setVisible(true);
		});
	}
}