package com.payment;
//Dependent Class
public class SodexoPayment implements IPayment{

	@Override
	public boolean processPayment(double billAmt) {
		//BLogic
		System.out.println("Sodexo Payment Processed... ");
		return true;
	}

	
}
