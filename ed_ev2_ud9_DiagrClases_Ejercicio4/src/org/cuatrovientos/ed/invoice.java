package org.cuatrovientos.ed;

import java.util.ArrayList;

public class invoice {

	private customer customer;
	ArrayList<product> product = new ArrayList<product>();
	
	invoice(String name) {
		customer = new customer(name);
	}
	public void add(product p) {
		this.product.add(p);
		
	}
	public void remove(int index) {
		this.product.remove(index);
	}
	public float total() {
		float result = 0;
		for (product product2 : product) {
			result += product2.total();
		}
		return result;
	}
	
}
