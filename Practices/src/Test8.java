class Animal
{
	void setf()
	{
		System.out.println("Hello Animal");
	}
}
class Dog extends Animal
{
	void setf()
	{
		System.out.println("Hello Dog");
	}
}
public class Test8 {

	public static void main(String[] args) {

			Animal a = new Dog();
			a.setf();
			
	}

}
/*
class Animal{  
 void eat(){System.out.println("animal is eating...");}  
}  
  
class Dog extends Animal{  
 void eat(){System.out.println("dog is eating...");}  
  
 public static void main(String args[]){  
  Animal a=new Dog();  
  a.eat();  
 }  
}
*/