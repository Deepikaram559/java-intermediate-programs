package Javaintermediateprograms;

class Dog
{
	int eyes=2;
	int tail=1;
	int nose=1;
	String name;
	String fur="softt;";
	
	
	public void eyes()
	{
		System.out.println("It has green eyes");
	}
	
	public void tail()
	{
		System.out.println("It will always tangles its tail");
	}
	
	public void nose()
	{
		System.out.println("It will use its nose to smell meat!");
	}
	
	public void barks()
	{
		System.out.println("It has very thick and nice furrrrr!");
	}
	
	public void name()
	{
		System.out.println("Our Dog name is Brownie");
	}
}

public class DogTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog obj1=new Dog();
		Dog obj2= new Dog();
		
		obj1.name();
		System.out.println(obj1.fur);
		
		obj2.tail();
		obj2.nose();
		obj2.eyes();
		

	}

}
