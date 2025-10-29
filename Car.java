package com.MR360.Relationship;

public class Car {
	String name;
	double price;
	String color;
	Engine engine;
	Car(String name , double price , String color , Engine engine)
	{
		this.name = name;
		this.price = price;
		this.color = color;
		this.engine = engine;
	}
	void carDetails()
	{
		System.out.println("the name is"+this.name);
		System.out.println("the price is"+this.price);
		System.out.println("the color is"+this.color);
	}

}
