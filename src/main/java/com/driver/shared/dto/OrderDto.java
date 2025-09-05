package com.driver.shared.dto;

public class OrderDto {

	private String orderId;
	private String items; // CSV string
	private float cost;
	private String userId;
	private boolean status;

	// Getters and Setters
	public String getOrderId() { return orderId; }
	public void setOrderId(String orderId) { this.orderId = orderId; }

	public String getItems() { return items; }
	public void setItems(String items) { this.items = items; }

	public float getCost() { return cost; }
	public void setCost(float cost) { this.cost = cost; }

	public String getUserId() { return userId; }
	public void setUserId(String userId) { this.userId = userId; }

	public boolean isStatus() { return status; }
	public void setStatus(boolean status) { this.status = status; }
}
