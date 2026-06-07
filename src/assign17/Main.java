package assign17;

public class Main {
	
	public static void selectionSort(Student[] students) {
		for(int i = 0; i < students.length - 1; i++) {
			for(int j = i + 1; j < students.length; j++) {
				if(students[i].age > students[j].age) {
					Student tmp = students[i];
					students[i] = students[j];
					students[j] = tmp;
				}
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student[] students = new Student[3];
		
		students[0] = new Student(100,22,45.0);
		students[1] = new Student(101,27,79.2);
		students[2] = new Student(102,23,55.9);
		
		System.out.println("BeforeSorting");
		printArray(students);
		
		selectionSort(students);
		
		System.out.println("AfterSorting");
		printArray(students);

	}
	
	public static void printArray(Student[] students) {
		for(int i=0;i<students.length;i++) {
			System.out.print("["+students[i].id+"/"+students[i].age+"/"+students[i].weight+"]");
		}
		System.out.println();
	}

}
