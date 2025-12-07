package com.ApnaCampus.SpringCore2;

public class Car {
	
	private String model;
	public Car(String model, double price) {
		super();
		this.model = model;
		this.price = price;
		System.out.print("Model:"+ this.model + "\n"+ "Price:"+ this.price);
	}

	private double price;
	
	public Car(String model) {
		this.model = model;
		System.out.print("Model:"+ this.model);
		
	}
	public Car( double price) {
		this.price = price;
		System.out.print("Price:"+ this.price);
	}
	
	 public Car() {
		 System.out.print("Car Calling.......");
	}

}
