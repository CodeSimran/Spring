package org.jsp.springannotationclasswork;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MyDataSource {
	
 private String driverClassName;
 @Value(value = "${jdbc.user.name}")
 private String username;
 @Value(value = "${jdbc.user.password}")
 private String password;
 private String url;
 
 
 
@Override
public String toString() {
	return "MyDataSource [driverClassName=" + driverClassName + ", username=" + username + ", password=" + password
			+ ", url=" + url + "]";
}
public String getDriverClassName() {
	return driverClassName;
}
public void setDriverClassName(String driverClassName) {
	this.driverClassName = driverClassName;
}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getUrl() {
	return url;
}
public void setUrl(String url) {
	this.url = url;
}
 

    
 
 
}
