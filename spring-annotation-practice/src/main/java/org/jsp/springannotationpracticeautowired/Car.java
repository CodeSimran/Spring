package org.jsp.springannotationpracticeautowired;

import org.springframework.stereotype.Component;

@Component
public class Car implements Engine{

	public void displayEngine() {
     System.out.println("Car engine displayed");		
	}

}
