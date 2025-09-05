package com.driver.io.entity;

import javax.persistence.*;

@Entity(name = "orders")
public class OrderEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(nullable = false, unique = true)
	private String orderId;

	@Column(nullable = false)
	private float cost;

	@Column(nullable = false)
	private String items;  // change from String[] to String

	@Column(nullable = false)
	private String userId;

	@Column(nullable = false)
	private boolean status;

	// getters and setters
	public long getId() { return id; }
	public void setId(long id) { this.id = id; }

	public String getOrderId() { return orderId; }
	public void setOrderId(String orderId) { this.orderId = orderId; }

	public float getCost() { return cost; }
	public void setCost(float cost) { this.cost = cost; }

	public String getItems() { return items; }
	public void setItems(String items) { this.items = items; }

	public String getUserId() { return userId; }
	public void setUserId(String userId) { this.userId = userId; }

	public boolean isStatus() { return status; }
	public void setStatus(boolean status) { this.status = status; }
}
