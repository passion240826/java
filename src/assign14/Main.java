package assign14;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		//Student[3] --> Student를 3개 저장할수있는 공간을 마련한거임
		//Student[], Student 이 두개는 차이가 있음
		//Student[] 말그대로 배열, 아무것도 없음
		// <타입> <이름> 
		Student[] students = new Student[3];
		
		students[0] = new Student();
		students[1] = new Student();
		students[2] = new Student();
		
		Scanner s = new Scanner(System.in);
		
		for(int i=0;i< students.length;i++) {
			System.out.print("Input "+i+" student id=");
			students[i].id = s.nextInt();
			System.out.print("Input "+i+" student age=");
			students[i].age = s.nextInt();
		}
		int maxAge = students[0].age;
		for(int i=1; i<students.length; i++) {
			if(students[i].age > maxAge) {
				maxAge = students[i].age;
			}
		}
		System.out.print("나이가 가장 많은 학생의 나이는 "+maxAge+"살 입니다.");
	}
}
