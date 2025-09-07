package org.jsp.springannotationpractice;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestGpay {
public static void main(String[] args) {
	ApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
	GPay gPay = context.getBean("GPay",GPay.class);
	gPay.getAccount().displayBalance();
}
}
