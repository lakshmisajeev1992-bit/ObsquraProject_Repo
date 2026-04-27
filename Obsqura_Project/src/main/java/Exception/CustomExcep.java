package Exception;

public class CustomExcep {
	static void CheckAge(int age)throws InvalidAgeExcep
	{
		if(age<18)
		{
			throw new InvalidAgeExcep("Sorry under age");
			
		}
		else
		{
			System.out.println("Welcome");
			
		}
	}

	public static void main(String[] args) {
		try {
			CheckAge(12);
			
		}
		catch(InvalidAgeExcep e)
		{
			System.out.println(e.getMessage());
		}

	}

}
