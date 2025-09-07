package org.jsp.springannotationclasswork;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestSources {
public static void main(String[] args) {
	ApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
	MySessionFactory s = context.getBean("MySessionFactory",MySessionFactory.class);
	
//	System.out.println(s.getHibernateProperties());
//	System.out.println(s.getMappingResources());
//	System.out.println(s.getResources);
	
	System.out.println(s);
}
}
