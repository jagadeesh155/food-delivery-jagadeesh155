package com.driver.model.request;

public class OrderDetailsRequestModel {

	private String[] items; // client can send array
	private float cost;
	private String userId;

	// Getters and Setters
	public String[] getItems() { return items; }
	public void setItems(String[] items) { this.items = items; }

	public float getCost() { return cost; }
	public void setCost(float cost) { this.cost = cost; }

	public String getUserId() { return userId; }
	public void setUserId(String userId) { this.userId = userId; }
}
