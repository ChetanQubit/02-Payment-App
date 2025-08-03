package com.payment;

public class App {
public static void main(String[] args) {

	IPayment cp = new CreditCardPayment();
	IPayment dp = new DebitCardPayment();
	IPayment sp = new SodexoPayment();
	
	PaymentService ps1 = new PaymentService(cp);//Constructor Based Injection
	ps1.doPayment(450.00);
	
	PaymentService service1 = new PaymentService();
	service1.setPayment(cp);//Setter Based Injection
	service1.doPayment(450.00);
	
	
	PaymentService ps2 = new PaymentService(dp);//Constructor Based Injection
	ps2.doPayment(520.00);
	
	PaymentService service2 = new PaymentService();
	service2.setPayment(dp);//Setter Based Injection
	service2.doPayment(520.00); 
	

	PaymentService ps3 = new PaymentService(sp);//Constructor Based Injection
	ps3.doPayment(447.00);

	PaymentService service3 = new PaymentService();
	service3.setPayment(sp);//Setter Based Injection
	service3.doPayment(447.00);
	
	// If you perform both Setter & Constructor then Setter will override the Constructor Value.
/*	
	IPayment cp = new CreditCardPayment();
	IPayment dp = new DebitCardPayment();
	IPayment cp = new CreditCardPayment();
	PaymentService ps= new PaymentService(cp);
	ps.setPayment(dp);
	ps.doPayment(100.00);
*/
}

}
	
	

