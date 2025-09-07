package org.jsp.springannotationautowired;

import org.springframework.stereotype.Component;

@Component
public class SBI implements BankAccount{

	public void displayBalance() {
  System.out.println("Welcome to SBI");
  System.out.println("Your Account Balanace is "+25000);
	}

}
