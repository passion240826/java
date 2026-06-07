package assign20_2;


class Parent {
	public String nation;
	
	public Parent() {
		// 2
		this("대한민국");
		// 3
		System.out.println("Parent() call");
		// 4
	}
	
	public Parent(String nation) {
		// 2-1
		this.nation = nation;
		// 2-2
		System.out.println("Parent(String nation) call");
		// 2-3
	}
}

	
class Child extends Parent {
	public String name;
	
	public Child() {
		// 1 --> super()
		this("홍길동");
		// 2
		System.out.println("Child() call");
		// 3
	}
	
	public Child(String name) {
		//1-1
		this.name = name;
		//1-2
		System.out.println("Child(String name) call");
		//1-3
	}
}	
	
public class Main {
	public static void main(String[] args) {
		Child child = new Child();
	}
	
}
