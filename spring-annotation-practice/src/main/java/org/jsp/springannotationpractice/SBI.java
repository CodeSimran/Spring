package org.jsp.springannotationpractice;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SBI implements BankAccount{

	public void displayBalance() {
      System.out.println("Welcome to SBI");
      System.out.println("Your Account Balance is "+250000);
	}

}
