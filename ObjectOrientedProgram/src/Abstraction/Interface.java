package Abstraction;

interface payments{
	void pay();
}
class upi implements payments{
	public void pay() {
		System.out.println("Payment Done using UPI");
	}
}
class credit implements payments{
	public void pay() {
		System.out.println("Payment Done using Credit Card");
	}
}
public class main{
	public static void main(String args[]) {
		upi u = new upi();
		u.pay();
		credit c = new credit();
		c.pay();
	}
}
