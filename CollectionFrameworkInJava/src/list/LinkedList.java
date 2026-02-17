package list;

public class LinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  LinkedList<Comparable> l = new LinkedList<Comparable>();
  l.add(100);
  l.add("Welcome");
  l.add(15.5);
  l.add('A');
  l.add(true);
  System.out.println(l);
  System.out.println("Number of elements in linked list is: " + l.size());
  l.remove(1);
  System.out.println("After removing elements from linked list: " + l);
  l.add(2,"python");
  System.out.println("After insertion: " + l);
  System.out.println(l.get(2));
  l.set(2,"C#");
  System.out.println("After replacing element: "+ l);
  System.out.println(l.contains("c#"));
  System.out.println(l.contains("c++"));
  System.out.println(l.isEmpty());
  System.out.println("Reading elements using for loop .........");
  for(int i =0; i<l.size(); i++) {
	  System.out.println(l.get(i));
  }
  System.out.println("Reading elements using for...each loop");
  for(Object e :l) {
	  System.out.println(e);
  }
  
  
	}

}
