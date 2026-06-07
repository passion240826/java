package assign22_1;

abstract class Animal{
	protected String name;
	
	public Animal(String name) {
		this.name = name;
		System.out.println("Animal 생성자 호출됨: "+name);
	}
	
	public abstract void makeSound();
}

class Dog extends Animal{
	
	public Dog(String name) {
		super(name);
		System.out.println("Dog 생성자 호출됨: "+name);
	}
	
	public void makeSound() {
		System.out.println(this.name +"가 멍멍 짖습니다.");
	}
}


public class Main {
	public static void main(String[] args) {
		Animal myDog = new Dog("밍찌");
		myDog.makeSound();
	}
}
