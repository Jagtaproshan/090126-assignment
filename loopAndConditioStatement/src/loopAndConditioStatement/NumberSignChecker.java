package loopAndConditioStatement;
import java.util.Scanner;

public class NumberSignChecker {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		int number = input.nextInt();
		
		if(number>0) {
			System.out.println("Positive number");
		}else if(number<0) {
			System.out.println("Negative number");
		}else {
			System.out.println("Zero");
		}
		
		input.close();
		System.out.println("Thanks for using my code!");
	}

}
