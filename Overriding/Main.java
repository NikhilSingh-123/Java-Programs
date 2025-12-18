package com.Overriding;

public class Main {
	public static void main(String[] args) {
		Dog d = new Dog();
		d.speak();
		Animal a = new Animal();
		a.speak();
		 
		Parent obj = new Child();
		obj.display(1);
		
		obj.show();
		
		
		
		
	}

}
