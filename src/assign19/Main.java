package assign19;

class Animal {
	void sound() {
		System.out.println("동물이 소리를 냅니다.");
	}
}

class Dog extends Animal{
	@Override
	void sound() {
		System.out.println("멍멍");
	}
}

class Cat extends Animal{
	@Override
	void sound() {
		System.out.println("야옹");
	}
}

public class Main {
	public static void main(String[] args) {
		Animal a1 = new Dog();
		Animal a2 = new Cat();
		Animal a3 = new Animal();
		
		a1.sound();
		a2.sound();
		a3.sound();
		
	}
}