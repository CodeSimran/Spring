package org.jsp.springannotationpracticeautowired;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Bike implements Engine{

	public void displayEngine() {
		System.out.println("Bike Engine Displayed");
	}

}
