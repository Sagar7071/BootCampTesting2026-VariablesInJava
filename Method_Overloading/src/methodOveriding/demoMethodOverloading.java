package methodOveriding;

class payment{
	void pay(int amount) {
		System.out.println("paying cash " + amount);
		
	}
	void pay(int amount,String cardtype) {
		System.out.println("paying  " + amount + "  using " + cardtype);
		
	}

	void pay(double amount) {
		System.out.println("paying online " + amount);
		
	}

}
public class demoMethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		payment p = new payment();
		p.pay(1000);
		p.pay(2500,"credit card");
		p.pay(1999.99);

	}

}
