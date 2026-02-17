package fileHandling;
import java.io.FileWriter;
import java.io.IOException;
public class FileWriting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        try {
        	FileWriter mywriter = new FileWriter("C:\\coforge Java Program\\sagar.txt");
        	mywriter.write("welcome to coforge...");
        	mywriter.close();
        	System.out.print("successfully wrote to the file");
        }
        catch(IOException e) {
        	System.out.println("An error occurred.");
        	e.printStackTrace();
        }
	}

}
