package MethodOverriding;

public class OnSeason extends OffSeason {
	void discount()
	{
float total=(amount-(amount*0.4f));
System.out.println("OnSeason amount is:"+total);
	}

}
