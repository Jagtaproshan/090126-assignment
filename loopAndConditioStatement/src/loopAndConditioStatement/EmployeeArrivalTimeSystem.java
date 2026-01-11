package loopAndConditioStatement;

import java.util.Scanner;

public class EmployeeArrivalTimeSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter arrival time (0–23): ");
        int time = sc.nextInt();
        
        if (time < 0 || time > 23) {
            System.out.println("Invalid time! Please enter hour between 0 - 23.");
        } 
        
        else if(time < 8){
        	System.out.println("Office not open");
        	
        }
        else if (time <= 9) {
            System.out.println("ALLOWED");
        }
        else {
            System.out.println("LATE ENTRY");
        }

        sc.close();
        
        System.out.println("Thanks for using my code!");
    }
}
