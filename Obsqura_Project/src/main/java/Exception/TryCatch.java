package Exception;

public class TryCatch {

	public static void main(String[] args) {
		try {
			int arr[]= {10,20,30};
			System.out.println(arr[5]);
			int a=1;
			int b=0;
	        int res=a/b;//throw arithmetic exception error
	        System.out.println(res);
			
		}
		catch(ArithmeticException e)
		{
			//System.out.println("Please enter valid  num cant divide by zero");
			//System.out.println(e.getMessage());
			e.printStackTrace();
			
		}
		catch(ArrayIndexOutOfBoundsException ai)
		{
			//System.out.println(ai.getMessage());
			ai.printStackTrace();
		}
		finally {
			System.out.println("always execute");
			
		}
	

	}

}
