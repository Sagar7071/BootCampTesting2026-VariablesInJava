package list;
import java.util.ArrayList;
public class listAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      ArrayList<Integer> arr = new ArrayList<Integer>();
      for(int i =0; i<10; i++) {
    	  arr.add(i+2);
      }
      for(int i =0; i<10; i++) {
    	  System.out.println(arr.get(i));
      }
	}

}
