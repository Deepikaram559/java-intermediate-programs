package Javaintermediateprograms;


class Shapes{
	int length;
	int width;
	
	public void printDimensions()
	{
		System.out.println("Dimensions are printed!!!");
	}
}

class Polygon extends Shapes{
	
	//Define the variables
	
}
class Circles extends Shapes{
	
	int radius;
	public void printDiameter()
	{
		System.out.println("Dimensions are printed!!!");
	}
	
}
public class MultilevelInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Circles obj= new Circles();
		obj.printDiameter();
		obj.printDimensions();

	}

}
