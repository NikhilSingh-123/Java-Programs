package com.Overriding;

public class Gpay extends Bank {
	
	
	@Override
	public void transaction() {
		
		System.out.println("get cashback of rs 100...");
	}
	
	public static void main(String[] args) {
		
		Gpay g = new Gpay();
		g.transaction();
	}
}
