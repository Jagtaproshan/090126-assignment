package MediumLevel;
import java.util.Scanner;

public class AtmWithdrawSolution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int accountBalance = sc.nextInt();
		int withdrawAmount = sc.nextInt();
		
		if(withdrawAmount % 100 != 0) {
			System.out.println("INVALID AMOUNT");
		}else if(accountBalance < withdrawAmount) {
			System.out.println("INSUFFICIENT BALANCE");
		}else {
			System.out.println("WITHDRAW SUCCESSFUL");
		}
		sc.close();
	
	}
}
