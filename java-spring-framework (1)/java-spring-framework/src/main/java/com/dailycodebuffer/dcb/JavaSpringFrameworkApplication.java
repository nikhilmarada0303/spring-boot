package com.dailycodebuffer.dcb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaSpringFrameworkApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(JavaSpringFrameworkApplication.class, args);
	}


//	@Autowired    method -1
//	private RazorpayPaymentService paymentService;

	//constructor dependency injection will look after bean    method-2
//	public JavaSpringFrameworkApplication(RazorpayPaymentService paymentService) {
//		this.paymentService = paymentService;
//	}

//	private RazorpayPaymentService paymentService=new RazorpayPaymentService();   //method-3



	//using an inteface
	private final PaymentService paymentService;

	public JavaSpringFrameworkApplication(PaymentService paymentService){
		this.paymentService=paymentService;
	}

	@Override
	public void run(String... args) throws Exception {
		String payment=paymentService.pay();
		System.out.println("Payment done: "+payment);
	}
}
