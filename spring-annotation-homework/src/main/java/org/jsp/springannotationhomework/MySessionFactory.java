package org.jsp.springannotationhomework;

import org.springframework.stereotype.Component;

@Component
public class MySessionFactory {
private MyDataSource dataSource;

public MyDataSource getDataSource() {
	return dataSource;
}

public void setDataSource(MyDataSource dataSource) {
	this.dataSource = dataSource;
}
    
}
