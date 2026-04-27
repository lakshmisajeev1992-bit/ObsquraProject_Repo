package Exception;

public class Throws {
	static void CheckBalance(int balance)throws Exception
	{
		if(balance<=1000)
		{
			throw new ArithmeticException("balance not enough");
		}
		System.out.println("welcome");
	
	}

	public static void main(String[] args) {
		try {
			Throws.CheckBalance(600);
		
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}

	}

}
