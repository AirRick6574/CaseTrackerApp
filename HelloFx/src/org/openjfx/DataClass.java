package org.openjfx;

import javafx.beans.property.SimpleStringProperty;

public class DataClass {
	
	private SimpleStringProperty data = new SimpleStringProperty();
	
	//Since most use strings, we pass in as string first then convert to simple string property
	public DataClass(String normal, String special1, String special2) {
		data.set(normal + "\n" + special1 + "\n" + special2);

	}

	public SimpleStringProperty dataProperty() {
		return data;
	}


}
