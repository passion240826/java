package assign21;


abstract class Animal {
	public abstract void printSound();
	
	public Animal(int a) {
		System.out.println("Animal 클래스 생성자 호출, 넘겨준숫자: " + a);
	}
	
	public void displayInfo() {
		System.out.println("나는 동물입니다.");
	}
}

class Cat extends Animal {
	public Cat(int a) {
		super(a);
	}

	public void printSound() {
		System.out.println("고양이는 야옹");
	}
}

public class Main {
	public static void main(String[] args) {
		Cat myCat = new Cat(1);
		myCat.printSound();
		myCat.displayInfo();
	}

}
