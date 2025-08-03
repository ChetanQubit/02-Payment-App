package com.payment;
//Dependent Class
public class DebitCardPayment implements IPayment{

	@Override
	public boolean processPayment(double billAmt) {
		//BLogic
		System.out.println("Debit Card Payment Processed... ");
		return true;
	}

	
}
