package Inheritance;

public class Cat extends Animal {
	void meow()
	{
		System.out.println("Meow Cat");
		System.out.println(name);//from parent class
	}

	public static void main(String[] args) {
	Cat c=new Cat();
	c.meow();
	c.MakeSound();//called from parent calls if main method separate then object should create for both class
		

	}

}
//public static void main(String args[])
//Animal a=new Animal();
//Cat c =new Cat();
//then call using object