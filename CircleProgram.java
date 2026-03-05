package Javaintermediateprograms;
//Single Inheritence is been used here//

class Shape
{
	int radius=2;
	int diameter;
	float circumferance;
	float area;
	float pi=3.14f;
	
	public void radius()
	{
	System.out.println("The radius of Circle is:"+radius);
	}
	
	public void diameter()
	{
		diameter=2*radius;
		System.out.println("The diameter is:"+diameter);
		
		
	}
	public void circumference()
	{
		float circumference = pi* diameter;
		System.out.println("The circumference is:"+ circumference);
	}
	
	
	
}

 class Circle extends Shape
{
	float area;
	public void CircleArea()
	{
		area=pi*radius*radius;
		System.out.println("The area of circle is: "+ area);
	}
	
}


public class CircleProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle obj= new Circle();
		
		obj.radius();
		obj.diameter();
		obj.circumference();
		obj.CircleArea();
		
	}

}
