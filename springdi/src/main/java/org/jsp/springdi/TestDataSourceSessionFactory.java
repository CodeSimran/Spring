package org.jsp.springdi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestDataSourceSessionFactory {
public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("mydatasource-mysessionfactory.xml");
		MySessionFactory f1 = context.getBean("session1",MySessionFactory.class);
		MySessionFactory f2 = context.getBean("session2",MySessionFactory.class);
		System.out.println(f1.getDataSource());
		System.out.println(f2.getDataSource());
		
	}
}
