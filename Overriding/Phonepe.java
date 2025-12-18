package com.Overriding;

public class Phonepe extends Bank {
	
	
@Override
public void transaction() {
	System.out.println("get cashback of rs 10...");
}

public static void main(String[] args) {
	
	Phonepe p = new Phonepe();
	p.transaction();
}
}
