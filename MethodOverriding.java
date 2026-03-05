package Javaintermediateprograms;



class Cat{
	String fur="HardBlack";
	
	public void jump()
	{
		System.out.println("Cats love to jump!!!");
	}
	
}

class kitten extends Cat{
	String fur="softgrey";
	
	public void jump()
	{
		System.out.println("Kittens loves to jump but softly");
	}
	
	
}


public class MethodOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		kitten obj= new kitten();
		obj.jump();
		System.out.println(obj.fur);

	}

}
