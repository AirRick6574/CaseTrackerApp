package org.openjfx;

import java.time.LocalDate;

import javafx.beans.property.SimpleStringProperty;

public class Test {
	//when using tables, you have to use a simple String Property to allow you to make changes
	private SimpleStringProperty firstName, lastName;
	private LocalDate birthday;
	
	private SimpleStringProperty data = new SimpleStringProperty();
	
	//Since most use strings, we pass in as string first then convert to simple string property
	public Test(String firstName, String lastName, LocalDate birthday) {
		super();
		this.firstName = new SimpleStringProperty(firstName);
		this.lastName = new SimpleStringProperty(lastName);
		this.birthday = birthday;
	}
	
	//Getters and setters
	public String getFirstName() {
		return firstName.get();
	}

	public void setFirstName(SimpleStringProperty firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName.get();
	}

	public void setLastName(SimpleStringProperty lastName) {
		this.lastName = lastName;
	}

	public LocalDate getBirthday() {
		return birthday;
	}

	public void setBirthday(LocalDate birthday) {
		this.birthday = birthday;
	}
	
	//ToString Methods
	

	
	
	
}
