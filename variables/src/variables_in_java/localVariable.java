package variables_in_java;

public class localVariable {
	public void calculate() {
		int height = 0;
		height = height+170;
		System.out.println("height is " + height + "cm");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          localVariable a = new localVariable();
          a.calculate();
	}

}
