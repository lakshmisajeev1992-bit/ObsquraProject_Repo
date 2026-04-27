package Exception;

public class ThrowDemo {

	public static void main(String[] args) {
		int balance=1000;
		if(balance<=1000)
		{
			throw new ArithmeticException("balance is not enough");
		}
		else
		{
			System.out.println("welcome");
		}

	}

}
