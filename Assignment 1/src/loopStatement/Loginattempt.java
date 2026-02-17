package loopStatement;

public class Loginattempt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int attempt = 1;
       while(attempt<=3) {
    	   System.out.println("Attempt" + attempt +":Trying to login...");
    	   attempt++;
       }
       System.out.println("Account Locked");
	}

}
