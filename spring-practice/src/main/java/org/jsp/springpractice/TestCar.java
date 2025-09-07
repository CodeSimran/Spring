package org.jsp.springpractice;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestCar {
public static void main(String[] args) {
	ApplicationContext context = new ClassPathXmlApplicationContext("car-engine.xml");
	Car1 c1 = context.getBean("myCar1",Car1.class);
	 c1.getE().start();
}
}
