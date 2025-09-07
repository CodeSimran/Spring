package org.jsp.springannotationpractice;

import org.springframework.stereotype.Component;

@Component
public class ICICI implements BankAccount{

	public void displayBalance() {
       System.out.println("Welcome to ICICI");
       System.out.println("Your Account Balance is "+390000);
	}
      
}
