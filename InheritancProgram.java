package Javaintermediateprograms;


class shape{
	int length=10;
	int width=20;
	public void area()
	{
		System.out.println("Area");
	}
	public void perimeter()
	{
		System.out.println("Peremeter");
	}
}

class Square extends shape{
	int sides=5;
	public void printSides()
	{
		System.out.println("The sides of square is: "+ sides);
	}
	
}

public class InheritancProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Square obj= new Square();
		obj.area();
		obj.perimeter();
		System.out.println("The length is:"+obj.length);
		System.out.println("The width is: "+ obj.width);
		obj.printSides();
	
	}

}
