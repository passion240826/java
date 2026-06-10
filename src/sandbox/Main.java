package sandbox;

//abstract는 클래스의 한 종류

interface Walkable {
	void walk();
}

abstract class Animal implements Walkable {
	public String spieces;
	
	Animal(String spieces) {
		this.spieces = spieces;
		System.out.println(spieces+"인 동물이 생성됨");
	}
	
	abstract void eat();
	
	@Override
	public void walk() {
		System.out.println("동물이 걷습니다.");
	}
}

class Lion extends Animal {
	Lion(String spieces) {
		super(spieces);
	}

	@Override
	void eat() {
		System.out.println(super.spieces + "는 고기를 먹습니다.");
	}
	
}

class Cat extends Animal {
	private String color;
	private int age;
	
	Cat(String color, int age) {
		super("고양이");
		this.color = color;
		this.age = age;
		System.out.println(color+"색의 " + age + "살인 고양이가 생성됨");
	}
	
	public void getOlder(int year) {
		this.age += year;
		System.out.println("이제 이 고양이는 " + this.age+"살 입니다.");
	}
	
	@Override
	public void walk() {
		System.out.println("야옹야옹 걷습니다.");
	}

	@Override
	void eat() {
		System.out.println(super.spieces+"는 캔을 먹습니다.");
	}
}

class Kitten extends Cat {
	Kitten(String color, int age) {
		super(color, age);
	}
	
	@Override
	void eat() {
		System.out.println(this.spieces+"는 츄르를 먹습니다.");
	}
}

public class Main {
	public static void main(String[] args) {
		Animal a = new Cat("빨강", 10);
		Animal b = new Lion("사자");
		Cat c = new Cat("갈", 8);
		Kitten d = new Kitten("핑크", 1);
		a.walk();
		b.walk();
		
		c.getOlder(1);
		
		b.eat();
		c.eat();
		d.eat();
	}
}
