package org.jsp.springdi;

public class Person {
private PanCard panCard;
public Person() {
	
}
public Person(PanCard panCard) {
	this.panCard = panCard;
}
public PanCard getPanCard() {
	return panCard;
}
public void setPanCard(PanCard panCard) {
	this.panCard = panCard;
}

}
