package org.jsp.springpractice;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class TestMyDataSource {
	public static void main(String[] args) {
		Resource r = new ClassPathResource("Car.xml");
		BeanFactory factory = new XmlBeanFactory(r);
		MyDataSource mydata = factory.getBean("mydatasource",MyDataSource.class);
		mydata.display();
	}
}
