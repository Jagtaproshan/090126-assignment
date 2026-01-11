package loopAndConditioStatement;
import java.util.Scanner;

public class DataTypeIdentifier {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int day = input.nextInt();
		
		switch(day) {
			case 1:
			System.out.println("Monday");
			System.out.println("WORKING DAY!");
			break;
			
			case 2:
			System.out.println("Tuesday");
			System.out.println("WORKING DAY!");
			break;
			
			case 3:
			System.out.println("Wednesday");
			System.out.println("WORKING DAY!");
			break;
			
			case 4:
			System.out.println("Thuresday");
			System.out.println("WORKING DAY!");
			break;
			
			case 5:
			System.out.println("friday");
			System.out.println("WORKING DAY!");
			break;
			
			case 6:
			System.out.println("Saturday");
			System.out.println("WEEKEND!");
			
			case 7:
			System.out.println("Sunday");
			System.out.println("WEEKEND!");
			break;
			
			default:
			System.out.println("INVALID DAY!");
		}
		
		
		input.close();
		
		System.out.println("Thaks for using my code!");
	}
}
