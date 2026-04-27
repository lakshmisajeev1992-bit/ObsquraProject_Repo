package Collection;

import java.util.ArrayList;

public class ArrListDemo {

	public static void main(String[] args) {
		ArrayList<String> clr=new ArrayList<>();
		clr.add("green");
		clr.add("black");
		clr.add("pink");
		clr.add("red");
			System.out.println(clr);
			
			//second array list
			ArrayList<String> clr1=new ArrayList<>();
			clr1.add("purple");
			clr1.add("yellow");
			clr1.add("pink");
			System.out.println(clr1);
			//clr.addAll(clr1);
			//System.out.println(clr);
			
			//to check common in both the list
			clr.retainAll(clr1);
			System.out.println("After retain:"+clr);
			//To remove all
			clr.removeAll(clr1);
			System.out.println(clr);
			
			
			clr.add(0,"red");//to add one more color at index 0
System.out.println(clr);//array list allow duplicates
//System.out.println(clr.get(3));//get the color of the index
//clr.set(2, "white");//to change the color of 2nd index
//System.out.println("After change:"+clr);

//to remove
clr.remove(0);
System.out.println("list after remove"+clr);
//contains
System.out.println(clr.contains("black"));//return true or false

// to get the size
System.out.println(clr.size());

//to clear the complete list

clr.clear();
System.out.println(clr);//empty list

	}

}
