package org.jsp.springannotationpractice;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestBatch {
public static void main(String[] args) {
	ApplicationContext context = new AnnotationConfigApplicationContext(MyConfigBatch.class);
	Batch batch = context.getBean("batch",Batch.class);
	System.out.println(batch.getStudentNames());
}
}
