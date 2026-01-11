package MediumLevel;
import java.util.Scanner;

public class EmployeePerformanceRating {
	public static void main(String[] args) {
		int score;
		Scanner sc = new Scanner(System.in);
		score = sc.nextInt();
		
		if(score>=75) {
			System.out.println("EXCELENT");
		} else if (score >= 50){
			System.out.println("GOOD");
		}else {
			System.out.println("NEED IMPROVEMENT");
		}
		
		
		sc.close();
	}
}
