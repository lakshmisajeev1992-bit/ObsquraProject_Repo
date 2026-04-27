package SuperKey;

public class Child extends Parent {
int num=22;
void Show() {
	super.display();// to call parent
	
    System.out.println("Child num is:"+num);
	System.out.println("Parent num is:"+super.num);

	}
Child(){
	super();
	System.out.println("Child constructor");
}
}
