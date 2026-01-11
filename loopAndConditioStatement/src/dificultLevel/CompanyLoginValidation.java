package dificultLevel;
import java.util.Scanner;

public class CompanyLoginValidation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int correctPassword = 1234;

        for (int i = 1; i <= 3; i++) {
            int enteredPassword = sc.nextInt();

            if (correctPassword == enteredPassword) {
                System.out.println("LOGIN SUCCESSFUL");
                return; // program yahin stop ho jayega
            }
        }

        System.out.println("ACCOUNT LOCKED");
		
		sc.close();
	}

}
