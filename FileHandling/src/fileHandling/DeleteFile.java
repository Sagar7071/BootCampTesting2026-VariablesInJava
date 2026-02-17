package fileHandling;
import java.io.File;
public class DeleteFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   File myobj = new File("C:\\coforge Java Program\\validation.csv");
   if(myobj.delete()) {
	   System.out.println("deleted the file" + myobj.getName());
   }
   else {
	   System.out.println("File already deleted");
   }
	}

}
