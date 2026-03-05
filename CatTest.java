package Javaintermediateprograms;



class Cat
{
	int eyes=2;
	int tail=1;
	int legs=3;
	
	public void jump()
	{
		System.out.println("Cat will jump!!!");
	}
	public void eats()
	{
		System.out.println("Cat loves to eat mices!!");
	}
	public void drinks()
	{
		System.out.println("Cat also drinks milk");
	}
}

public class CatTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cat obj=new Cat();
		//System.out.println(obj);
		obj.jump();
		obj.eats();
		obj.drinks();
	}

}
