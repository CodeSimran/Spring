package org.jsp.springdi.autowiring;

public class Car {
   private Engine engine;
   
   public Car() {
	   System.out.println("Car() called");
   }

public Car(Engine engine) {
	super();
	this.engine = engine;
}

public Engine getEngine() {
	return engine;
}

public void setEngine(Engine engine) {
	System.out.println("settter called");
	this.engine = engine;
}
   
   
   
}
