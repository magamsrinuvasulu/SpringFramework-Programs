package com.srinu.SpringRunners;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.time.*;
@Component
public class Product {
	@Value("${r.productId}")
	private int productId;
	@Value("${r.productName}")
	private String productName;
	@Value("${r.price}")
	private double price;
	@Value("${r.quantity}")
	private int quantity;
	@Value("${r.category}")
	private String category;
	@Value("${r.available}")
	private boolean available;
	@Value("${r.createdTime}")
	private LocalDateTime createdTime;
	public Product() {
		System.out.println("Product is Created...");
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	public LocalDateTime getCreatedTime() {
		return createdTime;
	}
	public void setCreatedTime(LocalDateTime createdTime) {
		this.createdTime = createdTime;
	}
}
