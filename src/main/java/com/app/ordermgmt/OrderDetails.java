package com.app.ordermgmt;

import java.util.Date;

public class OrderDetails {
	
	private Date orderDate;	
	private String itemName;
	private int orderQnty;
	private double unitPrice;
	
	public Date getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public int getOrderQnty() {
		return orderQnty;
	}
	public void setOrderQnty(int orderQnty) {
		this.orderQnty = orderQnty;
	}
	public double getUnitPrice() {
		return unitPrice;
	}
	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
	}
	public double getTotalPrice() {
		return getUnitPrice()*getOrderQnty();
	}
}
