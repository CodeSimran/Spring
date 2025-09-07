package org.jsp.springannotationpracticeautowired;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestEngine {
public static void main(String[] args) {
	ApplicationContext context = new AnnotationConfigApplicationContext(EngineConfig.class);
	PetrolPump petrol = context.getBean("petrol",PetrolPump.class);
	petrol.getPetrol().displayEngine();
}
}
