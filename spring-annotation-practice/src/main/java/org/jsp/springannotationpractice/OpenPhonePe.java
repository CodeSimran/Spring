package org.jsp.springannotationpractice;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class OpenPhonePe {
public static void main(String[] args) {
	AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
//	context.register(PhonePe.class);
	context.scan("org.jsp.springannotationpractice");
	context.refresh();
	PhonePe phonePe = context.getBean("phonePe",PhonePe.class);
	phonePe.open();
}
}
