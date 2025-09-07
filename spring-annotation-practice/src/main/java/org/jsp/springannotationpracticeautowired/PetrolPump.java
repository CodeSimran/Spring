package org.jsp.springannotationpracticeautowired;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class PetrolPump {
	@Qualifier(value = "Car")
	@Autowired
 private Engine petrol;

	public Engine getPetrol() {
		return petrol;
	}

	public void setPetrol(Engine petrol) {
		this.petrol = petrol;
	}
	
	
}
