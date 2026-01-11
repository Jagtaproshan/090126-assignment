package loopAndConditioStatement;
import java.util.Scanner;

public class NaturalNumbers {
	public static void main(String[] args) {
		int num;
		Scanner sc = new Scanner(System.in);
		num = sc.nextInt();
		
		for ( int i = 1; i<= num; i++) {
			System.out.println(i + "");
		}
		
		sc.close();
	}

}


