package Interface;

public class CreditCard implements PaymentInter
{

	@Override
	public void pay(double amount) {
		System.out.println("add"+amount+"Using credit card");
		
		
	}
	public static void main(String[] args) {
		PaymentInter p=new CreditCard();
		p.pay(25000);
	}
	
}
