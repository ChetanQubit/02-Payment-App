package com.payment;
//Dependent Class
public class CreditCardPayment implements IPayment{

	@Override
	public boolean processPayment(double billAmt) {
		//BLogic
		System.out.println("Credit Card Payment Processed... ");
		return true;
	}

	
}
