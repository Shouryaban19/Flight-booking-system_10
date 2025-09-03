package com.flightbooking.model;

public class Flight {
	private String flightId;
	private String flightName;
	private String sourceCity;
	private String destinationCity;
	private String departureTime;
	private String arrivalTime;
	private double price;
	private int availableSeats;

	// Constructor, getters and setters
	public Flight(String flightId, String flightName, String sourceCity, String destinationCity, String departureTime,
			String arrivalTime, double price, int availableSeats) {
		this.flightId = flightId;
		this.flightName = flightName;
		this.sourceCity = sourceCity;
		this.destinationCity = destinationCity;
		this.departureTime = departureTime;
		this.arrivalTime = arrivalTime;
		this.price = price;
		this.availableSeats = availableSeats;
	}

	// Getters
	public String getFlightId() {
		return flightId;
	}

	public String getFlightName() {
		return flightName;
	}

	public String getSourceCity() {
		return sourceCity;
	}

	public String getDestinationCity() {
		return destinationCity;
	}

	public String getDepartureTime() {
		return departureTime;
	}

	public String getArrivalTime() {
		return arrivalTime;
	}

	public double getPrice() {
		return price;
	}

	public int getAvailableSeats() {
		return availableSeats;
	}
}