package org.jsp.springannotationautowired;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestBank {
 public static void main(String[] args) {
	ApplicationContext context = new AnnotationConfigApplicationContext(BankConfig.class);
	Paytm paytm = context.getBean("paytm",Paytm.class);
	 paytm.getAccount().displayBalance();
}
}
