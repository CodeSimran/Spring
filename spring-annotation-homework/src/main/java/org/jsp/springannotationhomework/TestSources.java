package org.jsp.springannotationhomework;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestSources {
public static void main(String[] args) {
ApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
  MyDataSource source = context.getBean("source",MyDataSource.class);
  
  System.out.println(source.getPassword());
  System.out.println(source.getUsername());
}
}
