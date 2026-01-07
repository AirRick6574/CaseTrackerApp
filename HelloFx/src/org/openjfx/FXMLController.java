package org.openjfx;

import java.time.LocalDate;
import java.time.Month;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

public class FXMLController {
    
    @FXML
    private Label label;
    
    @FXML
    private Label testLabel;
    
    //Configure Table
    @FXML //Test is test.java object (Basically tell controller its expecting this object
    private TableView<Test> tableView;
//    @FXML 
//    private TableColumn<Test, String> firstNameColumn;
//    @FXML 
//    private TableColumn<Test, String> lastNameColumn;
//    @FXML 
//    private TableColumn<Test, LocalDate> birthdayColumn;
    @FXML 
    private TableColumn<DataClass, String> dataColumn;
    
    
    public void initialize() {
        //String javaVersion = System.getProperty("java.version");
        //String javafxVersion = System.getProperty("javafx.version");
       // label.setText("Hello, JavaFX " + javafxVersion + "\nRunning on Java " + javaVersion + ".");
        
        //testLabel.setText("PENIS");
        //label.setText("PETERS");
       
//    	//Sets up columns in the table
//    	firstNameColumn.setCellValueFactory(new PropertyValueFactory<Test, String>("firstName")); //Tell initialized variable to look for object name 
//    	lastNameColumn.setCellValueFactory(new PropertyValueFactory<Test, String>("lastName")); //Tell initialized variable to look for object name 
//    	birthdayColumn.setCellValueFactory(new PropertyValueFactory<Test, LocalDate>("birthday"));
    	
    	//Load Dummy Date
    	tableView.setItems(getPeople());

    	dataColumn.setCellFactory(null);
    	dataColumn.setCellValueFactory(cellData -> cellData.getValue().dataProperty());

    	// Enable multiline text
    	dataColumn.setCellFactory(col -> new TableCell<>() {
    		private final Text text = new Text();

    		{
    			text.wrappingWidthProperty().bind(col.widthProperty());
    		}

    		@Override
    		protected void updateItem(String item, boolean empty) {
    			super.updateItem(item, empty);
    			setGraphic(empty || item == null ? null : text);
    			if (!empty && item != null) {
    				text.setText(item);
    			}
    		}
    	});
    	
    }   
    
    //Method that will return an ObservableList of Test Objects
    //Observable Lists is a javafx tool that acts similar to a arrayList but with special features
    public ObservableList<Test> getPeople() {
    	
    	//Create knockoff ArrayList
    	ObservableList<Test> people = FXCollections.observableArrayList();
    	
    	
    	//Add Person
    	people.add(new Test("Frank", "Sinatra", LocalDate.of(1915, Month.DECEMBER, 12)));
    	people.add(new Test("Rebecca", "Fergusson", LocalDate.of(1986, Month.JULY, 21)));
    	people.add(new Test("MR.", "T", LocalDate.of(1952, Month.MAY, 21)));
    	
    	return people;
    }
}