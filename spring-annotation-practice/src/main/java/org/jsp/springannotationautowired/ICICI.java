package org.jsp.springannotationautowired;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
public class ICICI implements BankAccount{

	public void displayBalance() {
       System.out.println("Welcome to ICICI");
       System.out.println("Your Account Balance is"+28000);
	}

}
