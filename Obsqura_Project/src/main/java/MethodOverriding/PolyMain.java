package MethodOverriding;

public class PolyMain {

	public static void main(String[] args) {
		ClassPolyParent cp=new ClassPolyParent();//method overriding which class obj is created that method is called
		cp.pay();
		PolyChild pc=new PolyChild();
		pc.pay();

	}

}
