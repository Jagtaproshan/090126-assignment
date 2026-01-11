package dificultLevel;
import java.util.Scanner;

public class ElectricityBillCalculator {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int units = sc.nextInt();
	int billPay = 0;
	
	if(units<=100) {
		billPay = units * 5;	
	}
	else if(units <= 200) {
		billPay = (100 * 5) + (units - 100) * 7;
	}else {
		billPay = (100*5) + (100 * 7) + (units - 200) * 10;	
	}
	System.out.println(billPay);
	sc.close();
}
}
