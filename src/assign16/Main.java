package assign16;

import java.util.Scanner;

public class Main {
	
	public static double getMaxWeight(Student[] students) {
		double max_Weight = students[0].weight;
				for(int i=1;i<students.length;i++) {
					if(students[i].weight > max_Weight) {
						max_Weight = students[i].weight;
					}
				}
				return max_Weight;
				
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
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
		}
		
		double max_Weight = getMaxWeight(students);
		
		System.out.print("Max Weight="+max_Weight);
		

	}

}
