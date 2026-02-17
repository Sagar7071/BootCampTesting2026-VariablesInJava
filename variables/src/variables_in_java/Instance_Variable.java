package variables_in_java;

public class Instance_Variable {
	public int rollNum;
	public String name;
	public int totalMarks;
	public int number;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Instance_Variable in = new Instance_Variable();
		in.rollNum = 34;
		in.name = "sagar";
		in.totalMarks = 100;
		in.number = 83736;
		System.out.println(in.rollNum);
		System.out.println(in.name);
		System.out.println(in.totalMarks);
		System.out.println(in.number);
	}

}
