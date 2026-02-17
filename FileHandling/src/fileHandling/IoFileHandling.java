package fileHandling;
import java.io.File;
public class IoFileHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
               try {
            	   File myObj = new File("C:\\coforge Java Program\\validation.csv");
            	   if((myObj.createNewFile())) {
            		   System.out.println("file created Successfully " + myObj.getName());
            		   System.out.println("Absoloute Path " + myObj.getAbsolutePath());
      
            	   }
            	   else {
            		   System.out.println("file already exist");
            	   }
            	   
             } catch(Exception e) {
            	 System.out.println("an error occured");
            	 e.printStackTrace();
             }
	}

}
