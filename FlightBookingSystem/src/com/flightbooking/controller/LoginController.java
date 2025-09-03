package com.flightbooking.controller;

import com.flightbooking.view.LoginFrame;
import com.flightbooking.view.MainFrame;

public class LoginController {
	private LoginFrame loginFrame;
	private MainFrame mainFrame;

	public LoginController(LoginFrame loginFrame) {
		this.loginFrame = loginFrame;
	}

	public void handleLogin() {
		String username = loginFrame.getUsername();
		String password = loginFrame.getPassword();

		if (username.equals("shourya") && password.equals("1234")) {
			loginFrame.dispose();
			mainFrame = new MainFrame();
			mainFrame.setVisible(true);
		} else {
			loginFrame.showError("Invalid username or password");
			loginFrame.clearFields();
		}
	}
}