package fileHandling;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class ReadFile {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
        try {
        	File myObj = new File("C:\\coforge Java Program\\Sagar.txt");
        	Scanner myreader = new Scanner(myObj);
        	while(myreader.hasNextLine()) {
        		String data = myreader.nextLine();
        		System.out.println(data);
        	}
        	myreader.close();
        }
        catch(FileNotFoundException e) {
        	System.out.println("an error occured - File Not Found");
        	e.printStackTrace();
        }
	}

}
