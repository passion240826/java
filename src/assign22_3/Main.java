package assign22_3;

interface Flyable{
	void fly();
}

interface Swimmable{
	void swim();
}

class Duck implements Flyable, Swimmable{
	public void fly() {
		System.out.println("오리가 날고 있습니다!");
	}
	public void swim() {
		System.out.println("오리가 물에서 수영하고 있습니다!");
	}
}

public class Main {
	public static void main(String[] args) {
		Flyable d = new Duck();
		Swimmable e = new Duck();
		Duck g = new Duck();
		d.fly();
		e.swim();
		g.fly();
		g.swim();
	}

}
