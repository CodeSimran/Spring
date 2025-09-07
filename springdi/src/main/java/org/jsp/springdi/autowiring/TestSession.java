package org.jsp.springdi.autowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestSession {
	public static void main(String[] args) {
		
	ApplicationContext context = new ClassPathXmlApplicationContext("session.xml");
	MySessionFactory s = context.getBean("MySessionFactory",MySessionFactory.class);
	System.out.println(s.getDataSource());
	System.out.println(s.getHibernateProperties());
	System.out.println(s.getMappingResources());
	
	
	}
	
}
