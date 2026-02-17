package list;
import java.util.ArrayList;
public class list_in_Java {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> arr = new ArrayList<String>();
		arr.add("sagar");
		arr.add("ashish");
		arr.add("gahag");
		arr.add("fagahaj");
		arr.add("afaga");
		String ans = arr.get(3);
		System.out.println(ans);
		System.out.println(arr);
		int size = arr.size();
		for(int i =0; i<size; i++) {
			System.out.println(arr.get(i));
		}
		for(String str:arr) {
			System.out.println(str);
		}

	}

}
