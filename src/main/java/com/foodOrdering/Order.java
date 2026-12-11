package com.foodOrdering;

import java.util.List;
import java.util.ArrayList;

public class Order {
	
	private String customerName;
	private String mobileNumber;
	private List<String> foodItems;
	private int quantity;
	private String orderType;
	private double totalAmount;
	
	public Order(String customerName, String mobileNumber, List<String> foodItems, int quantity, String orderType,
			double totalAmount) {
		
		this.customerName = customerName;
		this.mobileNumber = mobileNumber;
		this.foodItems = foodItems;
		this.quantity = quantity;
		this.orderType = orderType;
		this.totalAmount = totalAmount;
		}
	
	  public String getCustomerName() {
	        return customerName;
	    }
	
	public String getMobileNumber() {
		return mobileNumber;
	}
	public List<String> getFoodItems() {
		return foodItems;
	}
	public int getQuantity() {
		return quantity;
	}
	public String getOrderType() {
		return orderType;
	}
	public double getTotalAmount() {
		return totalAmount;
	}

}
	
	