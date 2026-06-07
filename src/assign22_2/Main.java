package assign22_2;

interface Movable{
	void move();
}

class Car implements Movable {
	private String model;
	
	public Car(String model){
		this.model = model;
		System.out.println("Car 생성자 호출:" +model);
	 }
	
	public void move() {
		System.out.println(model+"가 움직입니다.");
	}
}

public class Main {
	public static void main(String[] args) {
		Movable mycar = new Car("페라리");
		mycar.move();
	}
}
