package sandbox_2;

import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidNameException extends Exception{
	String msg;
	
	public InvalidNameException(String msg) {
		this.msg = msg;
	}
	public String toString() {
		return "InvalidNameException: " + msg;
	}
}

class InvalidSalaryException extends Exception{
	String msg;
	
	public InvalidSalaryException(String msg) {
		this.msg = msg;
	}
	public String toString() {
		return "InvalidSalaryException: " + msg;
	}
}


interface Worker{
	void login();
}

class Employee{
	private String name;
	private int salary;
	
	public Employee(String name, int salary) throws InvalidNameException,InvalidSalaryException{
		
		if(name == null) {
			throw new InvalidNameException("이름이 null 입니다.");
		}
		if(name.trim().length()== 0) {
			throw new InvalidNameException("이름은 공백일 수 없습니다.");
		}
		if(salary < 0) {
			throw new InvalidSalaryException("월급은 음수일 수 없습니다.");
		}
		this.name = name;
		this.salary = salary;

	}
	
	public String getName() {
		return this.name;
	}
	
	public int getSalary() {
		return this.salary;
	}
	
	public void work() {
		System.out.println("직원이 일합니다.");
	}
	
	public void printInfo() {
		System.out.println("이름:" + this.name +", 월급: " + this.salary );
	}
}

class Developer extends Employee implements Worker{
	
	public Developer(String name, int salary) throws InvalidNameException, InvalidSalaryException {
		super(name, salary);
	}
		@Override
		public void work() {
			System.out.println("개발자가 프로그램을 개발합니다.");
		}
		
		@Override
		public void login() {
			System.out.println("개발자가 개발 시스템에 로그인합니다.");
		}
	}


class Designer extends Employee implements Worker{
	
	public Designer(String name, int salary) throws InvalidNameException, InvalidSalaryException {
		super(name, salary);
		
	}
	@Override
	public void work() {
		System.out.println("디자이너가 화면을 디자인합니다.");
	}	
	@Override
	public void login() {
		System.out.println("디자이너가 디자인 시스템에 로그인합니다.");
	}
}


public class Main {
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		Employee employee = null;
		
		while(true) {
			
			System.out.println();
			System.out.println("===== 직원 관리 프로그램 =====");
			System.out.println("1. 개발자 생성");
			System.out.println("2. 디자이너 생성");
			System.out.println("3. 직원 정보 출력");
			System.out.println("4. 일하기");
			System.out.println("5. 로그인");
			System.out.println("0. 종료");
			System.out.print("선택 : ");

			int menu = s.nextInt();
			s.nextLine();
			
			try {
			
			if(menu == 1) {
				System.out.print("이름 입력 : ");
				String name = s.nextLine();

				System.out.print("월급 입력 : ");
				int salary = s.nextInt();
				s.nextLine();

				employee = new Developer(name, salary);

				System.out.println("개발자 생성 완료");
			}
			
			else if(menu == 2) {
				System.out.print("이름 입력 : ");
				String name = s.nextLine();

				System.out.print("월급 입력 : ");
				int salary = s.nextInt();
				s.nextLine();

				employee = new Designer(name, salary);

				System.out.println("디자이너 생성 완료");
			}
			
			else if (menu == 3) {

				if (employee == null) {
					System.out.println("직원을 먼저 생성하세요.");
				}
				else {
					employee.printInfo();
				}
			}

			else if (menu == 4) {

				if (employee == null) {
					System.out.println("직원을 먼저 생성하세요.");
				}
				else {
					employee.work();
				}
			}
			
			else if (menu == 5) {

				if (employee == null) {
					System.out.println("직원을 먼저 생성하세요.");
				}
				else {

					if (employee instanceof Developer) {

						Developer d = (Developer) employee;
						d.login();
					}

					else if (employee instanceof Designer) {

						Designer d = (Designer) employee;
						d.login();
					}
				}
			}
			
			else if (menu == 0) {

				System.out.println("프로그램 종료");
				break;
			}

			else {

				System.out.println("잘못된 메뉴입니다.");
			}
		}catch(InvalidNameException e) {
			System.out.println(e);
		}
		catch(InvalidSalaryException e) {
			System.out.println(e);
		}
		catch (InputMismatchException e) {
				System.out.println(e);
		}
       finally {
			System.out.println("메뉴로 돌아갑니다.");
		}
	}

		s.close();
		}
	}






