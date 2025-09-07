package org.jsp.springannotationpractice;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestACAC {
public static void main(String[] args) {
	ApplicationContext  context  = new AnnotationConfigApplicationContext("org.jsp.springannotationpractice"); 
	PhonePe phonePe = context.getBean("phonePe",PhonePe.class);
	Paytm paytm = context.getBean("paytm",Paytm.class);
	phonePe.open();
	paytm.open();
}
}
