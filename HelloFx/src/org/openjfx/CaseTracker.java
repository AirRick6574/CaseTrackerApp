package org.openjfx;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class CaseTracker {
	
	public static CaseTypes[] list = new CaseTypes[3];
	
	public static void main(String[] args) throws FileNotFoundException {
		
		//Create available systems
		for (int i = 0; i < 3; i++) {
			list[i] = new CaseTypes(); 
		}
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Which System to use (0-2) ?");
		int input = scanner.nextInt();
		
		list[input].inputCasesAdded(); 
		
	}
}
