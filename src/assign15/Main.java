package assign15;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Student[] students = new Student[2];
	
		Scanner s = new Scanner(System.in);
	
		for(int i=0; i<students.length; i++) {
			System.out.print("Input "+i+" student id=");
			int id = s.nextInt();
			System.out.print("Input "+i+" student age=");
			int age = s.nextInt();
			System.out.print("Input "+i+" student weight=");
			double weight = s.nextDouble();
	
			students[i] = new Student(id, age, weight);
		}for(int i=0; i<students.length; i++) {
			System.out.println(i+"student id="+students[i].id+" age="+students[i].age);
			}
			
		}
	}

