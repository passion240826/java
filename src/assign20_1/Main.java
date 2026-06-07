package assign20_1;


class Parent {
	public String name;
	
	//매개 변수가 있는 생성자
	//public Parent() {}
	
	public Parent(String name) {
		this.name = name;
	}
}

class Child extends Parent {
	public int studentNo;
	
	public Child(String name, int studentNo) {
		super(name);
		this.studentNo = studentNo;
	}
}

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
