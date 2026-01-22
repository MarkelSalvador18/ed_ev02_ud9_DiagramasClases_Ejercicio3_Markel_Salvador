package org.cuatrovientos.ed;

public class product {

	private String name;
	private int qty;
	private float price;
	
	public product() {
		this.name = "";
		this.qty = 0;
		this.price = 0f;
	}
	public product(String name, int qty, float price) {
		this.name = name;
		this.qty = qty;
		this.price = price;
		
		
	}
	public String toString() {
		return this.name+" "+this.qty+" "+this.price;
	}
	public float total() {
		return this.qty * this.price;
	}
	
}
