package SuperKey;

public class ClassTwo extends ColorsOne{
	String color="Yellow";
	ClassTwo()
	{
		super();
		System.out.println("Classtwo constructor");
		
	
	}
	void SecondMethod() {
		System.out.println("Second method");
		super.ColorMethod();
		System.out.println("class one variable:"+super.color);
		
	}

}
