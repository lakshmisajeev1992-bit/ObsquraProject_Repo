package AccessModifiers;

public class Test1 {

	public static void main(String[] args) {
		Modifiers m=new Modifiers();
		System.out.println(m.id);
		System.out.println(m.S);
		//System.out.println(m.age);//private cannot access
		System.out.println(m.company);
	

	}

}
