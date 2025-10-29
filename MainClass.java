package com.MR360.Relationship;

public class MainClass {
	public static void main(String[] args) {
		Engine e = new Engine("Petrol" , 1000 , 5);
		Car c = new Car("audi" , 1234.234 , "black" , e);
		c.carDetails();
		c.engine.engineDetails();
	}

}
