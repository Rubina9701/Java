package ManagementSystem;

public class Main {
	public static void main(String[] args) {
		System.out.println("Student Management System");
		GradeCalculator gc = new GradeCalculator();
        int[] marks = {80, 75, 90};

        System.out.println("Average Grade: " + gc.calculateAverage(marks));
	}

}
