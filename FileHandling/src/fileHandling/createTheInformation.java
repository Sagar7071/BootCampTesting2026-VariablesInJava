package fileHandling;

import java.io.File;

public class createTheInformation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File myobj = new File("C:\\coforge Java Program\\validation.csv");
		if(myobj.exists()) {
			System.out.println("File Name is "+  myobj.getName());
			System.out.println("Absolute Path is" + myobj.getAbsolutePath());
			System.out.println("File Name is " + myobj.canWrite());
			System.out.println("File Name is " + myobj.canRead());
			System.out.println("File Name is " + myobj.length());
		}
		else {
			System.out.println("This file does not exist");
		}

	}

}
