package MethodOverriding;

public class OffSeason {
	float amount=1000;
	float total;
	void discount()
	
	{
		float total=(amount-(amount*0.015f));
		System.out.println("OffSeason discount amount is:"+total);
	}


}
