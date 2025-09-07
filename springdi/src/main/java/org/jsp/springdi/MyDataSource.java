package org.jsp.springdi;

public class MyDataSource {
  private String url;
  private String user;
  private String password;
  private String driverClassName;
  
 
@Override
public String toString() {
	return "MyDataSource [url=" + url + ", user=" + user + ", password=" + password + ", driverClassName="
			+ driverClassName + "]";
}


public String getUrl() {
	return url;
}
public void setUrl(String url) {
	this.url = url;
}
public String getUser() {
	return user;
}
public void setUser(String user) {
	this.user = user;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getDriverClassName() {
	return driverClassName;
}
public void setDriverClassName(String driverClassName) {
	this.driverClassName = driverClassName;
}
  
  
}
