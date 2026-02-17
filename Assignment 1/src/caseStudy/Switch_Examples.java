package caseStudy;
import java.util.*;
public class Switch_Examples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Current day and month");
		String str = sc.next();
		int num = sc.nextInt();
		 switch(num){
		   case 1: 
			   System.out.println(str + "january");
		   break;
		   
		   case 2: 
			   System.out.println(str +"feburary");
		   break;
		   case 3: 
			   System.out.println(str +"March");
		   break;
		   case 4: 
			   System.out.println(str +"April");
		   break;
		   case 5: 
			   System.out.println(str +"May");
		   break;
		   case 6: 
			   System.out.println(str +"June");
		   break;
		   case 7: 
			   System.out.println(str +"July");
		   break;
		   case 8: 
			   System.out.println(str +"August");
		   break;
		   case 9: 
			   System.out.println(str + "September");
		   break;
		   case 10: 
			   System.out.println(str + "October");
		   break;
		   case 11: 
			   System.out.println(str + "November");
		   break;
		   case 12: 
			   System.out.println(str + "December");
		   break;
		   default: 
			   System.out.println("Try Again");
	}

	}

}
