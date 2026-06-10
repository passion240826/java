package assign23;

//에러문 잘 표기
import java.util.Scanner;

//계좌 생성 관련 예외
class InvalidIdException extends Exception {
	String msg;

	public InvalidIdException(String msg) {
		this.msg = msg;
	}

	@Override
	public String toString() {
		return "InvalidIdException : " + msg;
	}
} 

//은행 업무 관련 예외
class IllegalBankingActionException extends Exception {
	String msg;

	public IllegalBankingActionException(String msg) {
		this.msg = msg;
	}

	@Override
	public String toString() {
		return "IllegalBankingActionException : " + msg;
	}
}

class BankAccount {
	String id;
	int amount = 0;

	// id가 null이면 예외
	// id가 10글자 이상이면 예외
	// id가 공백뿐이면 예외
	public BankAccount(String id) throws InvalidIdException {

		if (id == null) {
			throw new InvalidIdException("ID가 null 입니다.");
		}

		if (id.length() >= 10) {
			throw new InvalidIdException("ID는 10글자 미만이어야 합니다.");
		}

		if (id.trim().length() == 0) {
			throw new InvalidIdException("ID는 공백만 입력할 수 없습니다.");
		}

		this.id = id;
	}

	// amount가 0보다 작을 때 예외
	public void deposit(int amount) throws IllegalBankingActionException {

		if (amount < 0) {
			throw new IllegalBankingActionException("음수 금액은 입금할 수 없습니다.");
		}

		this.amount += amount;

		System.out.println(amount + "원 입금 완료");
		System.out.println("현재 잔액 : " + this.amount);
	}

	// 현재 금액보다 더 많은 금액을 인출하려고 할 때 예외
	public void withdraw(int amount) throws IllegalBankingActionException {

		if (amount < 0) {
			throw new IllegalBankingActionException("음수 금액은 출금할 수 없습니다.");
		}

		if (amount > this.amount) {
			throw new IllegalBankingActionException("잔액이 부족합니다. 현재 잔액 : " + this.amount);
		}

		this.amount -= amount;

		System.out.println(amount + "원 출금 완료");
		System.out.println("현재 잔액 : " + this.amount);
	}

	public void printInfo() {
		System.out.println("계좌 ID : " + id);
		System.out.println("현재 잔액 : " + amount);
	}
}

public class Main {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		BankAccount account = null;

		while (true) {

			System.out.println();
			System.out.println("===== 은행 프로그램 =====");
			System.out.println("1. 계좌 만들기");
			System.out.println("2. 입금");
			System.out.println("3. 인출");
			System.out.println("4. 계좌 정보");
			System.out.println("0. 종료");
			System.out.print("선택 : ");

			int menu = s.nextInt();
			s.nextLine();

			try {

				if (menu == 1) {

					System.out.print("계좌 ID 입력 : ");
					String id = s.nextLine();

					account = new BankAccount(id);

					System.out.println("계좌 생성 완료");

				} else if (menu == 2) {

					if (account == null) {
						System.out.println("계좌를 먼저 생성하세요.");
						continue;
					}

					System.out.print("입금 금액 : ");
					int money = s.nextInt();

					account.deposit(money);

				} else if (menu == 3) {

					if (account == null) {
						System.out.println("계좌를 먼저 생성하세요.");
						continue;
					}

					System.out.print("출금 금액 : ");
					int money = s.nextInt();

					account.withdraw(money);

				} else if (menu == 4) {

					if (account == null) {
						System.out.println("계좌를 먼저 생성하세요.");
					} else {
						account.printInfo();
					}

				} else if (menu == 0) {

					System.out.println("프로그램 종료");
					break;

				} else {

					System.out.println("잘못된 메뉴입니다.");
				}

			} catch (InvalidIdException e) {

				System.out.println(e);

			} catch (IllegalBankingActionException e) {

				System.out.println(e);

			} finally {

				System.out.println("메뉴로 돌아갑니다.");
			}
		}

		s.close();
	}
}