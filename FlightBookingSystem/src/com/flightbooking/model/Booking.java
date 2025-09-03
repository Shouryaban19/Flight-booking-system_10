package com.flightbooking.model;

import java.sql.Timestamp;
import java.util.Date;

public class Booking {
	private String ticketNumber;
	private String flightId;
	private String passengerName;
	private Date journeyDate;
	private Timestamp bookingDate;
	private String status;

	// Constructor, getters and setters
	public Booking(String ticketNumber, String flightId, String passengerName, Date journeyDate, Timestamp bookingDate,
			String status) {
		this.ticketNumber = ticketNumber;
		this.flightId = flightId;
		this.passengerName = passengerName;
		this.journeyDate = journeyDate;
		this.bookingDate = bookingDate;
		this.status = status;
	}

	// Getters
	public String getTicketNumber() {
		return ticketNumber;
	}

	public String getFlightId() {
		return flightId;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public Date getJourneyDate() {
		return journeyDate;
	}

	public Timestamp getBookingDate() {
		return bookingDate;
	}

	public String getStatus() {
		return status;
	}
}