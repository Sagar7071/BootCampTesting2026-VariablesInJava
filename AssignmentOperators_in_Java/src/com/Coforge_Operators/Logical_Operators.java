package com.Coforge_Operators;

public class Logical_Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a = 10;
int b = 20;
int c = 20;
int d = 0;
System.out.println("var1 = " + a);
System.out.println("var2 = " + b);
System.out.println("var3 = " + c);
System.out.println("var4 = " + d);

//using logical and to verify
//Two Constraints
if((a<b)&& (b==c)) {
	d = a+b+c;
	System.out.println("The sum is: " + d);
}
else {
	System.out.println("False Condition");
}

	}

}
