package ManagementSystem;

public class GradeCalculator {
	public double calculateAverage(int[] marks) {
		int total = 0;
		for(int mark : marks) {
			total += mark;
			
		}
		return(double) total/marks.length;
	}

}
