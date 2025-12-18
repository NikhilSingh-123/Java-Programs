package com.Overriding;

 class Child extends Parent{
	
	 public void display(int a) {
		 System.out.println("This is a Child class method");
	 }
	 
	 public static void display() {
		 System.out.println("Static method of child");
	 }
	 
	 public void show() {
		 System.out.println("Instance method in child");
	 }
	 
	 public static void main(String[] args) {
		
		 Parent p = new Parent();
		 p.display(1);
		 Child c = new Child();
		 c.display(3);
	}

}
