package Javaintermediateprograms;

public class MethodOverloading {
	public void add(int num1, int num2)
	{
		int sum= num1+num2;
		System.out.println("Sum of two numbers: "+ sum);
	}
	
	public void add(int num1, float num2)
	{
		float sum= num1+ num2;
		System.out.println("Sum of two numbers: "+ sum);
		
	}
	
	public void add(float num1, float num2)
	{
		float sum= num1+num2;
		System.out.println("Sum of two numbers is: "+ sum);
	}
	
	public void add(float num1, int num2)
	{
		float sum= num1+num2;
		System.out.println("Sum of two numbers is: "+ sum);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverloading obj= new MethodOverloading();
		
		obj.add(2, 20.1f);
		obj.add(2,2);
		obj.add(2.2f, 2.5f);
		obj.add(2.5f,20);
		

	}

}
