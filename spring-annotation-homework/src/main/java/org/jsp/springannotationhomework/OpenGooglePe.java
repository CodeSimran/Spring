package org.jsp.springannotationhomework;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class OpenGooglePe {
	public static void main(String[] args) {
	AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
//	context.getBean("googlePe",GooglePe.class);
	context.scan("org.jsp.springannotationhomework");
	context.refresh();
	GooglePe googlePe = context.getBean("googlePe",GooglePe.class);
	googlePe.open();
	  
	}
	
}
