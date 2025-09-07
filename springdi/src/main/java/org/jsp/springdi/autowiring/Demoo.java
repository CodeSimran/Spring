package org.jsp.springdi.autowiring;

public class Demoo {
	static {
		System.out.println("Demo class has been loaded");
	}
	public Demoo() {
        System.out.println("Demo is instantiated");		

	}
	
	public void hii()  {
		System.out.println("Demo has been initialized");

	}
	public void byee()  {
		System.out.println("Demo has been destroyed");

	}
}
