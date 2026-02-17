package AbstractClass;

public class C_03_HR_Department {
   public void dept() {
	   System.out.println("Department:Engineering,IT");
   }
   public void salary() {
	   System.out.println("Salary:This is Salary Block");
   }
   public void bonus() {
	   System.out.println("Bonus:This is Bonus Block");
   }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C_03_HR_Department obj = new C_03_HR_Department();
		obj.dept();
		obj.salary();
		obj.setup();
		obj.support();
		obj.bonus();
      System.out.println("============================");
      C_02_ITDepartment obj1 = new C_03_HR_Department();
        obj1.dept();
		obj1.salary();
		obj1.setup();
		obj1.support();
	}

}
