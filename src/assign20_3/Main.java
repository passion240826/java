package assign20_3;


class Tire {
	public void run() {
		System.out.println("일반 타이어가 굴러갑니다.");
	}
}

class SnowTire extends Tire {
	public void run() {
		System.out.println("스노우 타이어가 굴러갑니다.");
	}
}

public class Main {

	public static void main(String[] args) {
		SnowTire a = new SnowTire();
		Tire b = a;//생성안하고, snowTire타입을 Tire타입이라고도 할 수 있음을 보이기 위함
		Tire c = new Tire();
		
		a.run();
		b.run();
		c.run();
		

	}

}
