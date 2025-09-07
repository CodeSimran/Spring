package org.jsp.springannotationclasswork;

import java.util.List;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class MySessionFactory {
  private MyDataSource myDataSource;
  private MyDataSource yourDataSource;
  @Autowired
  @Qualifier("getResources")
  private List<String> mappingResources;
  private Properties hibernateProperties;
  
  
public MyDataSource getMyDataSource() {
	return myDataSource;
}
public void setMyDataSource(MyDataSource myDataSource) {
	this.myDataSource = myDataSource;
}
public MyDataSource getYourDataSource() {
	return yourDataSource;
}
public void setYourDataSource(MyDataSource yourDataSource) {
	this.yourDataSource = yourDataSource;
}
public List<String> getMappingResources() {
	return mappingResources;
}
public void setMappingResources(List<String> mappingResources) {
	this.mappingResources = mappingResources;
}
public Properties getHibernateProperties() {
	return hibernateProperties;
}
public void setHibernateProperties(Properties hibernateProperties) {
	this.hibernateProperties = hibernateProperties;
}
  
  
}
