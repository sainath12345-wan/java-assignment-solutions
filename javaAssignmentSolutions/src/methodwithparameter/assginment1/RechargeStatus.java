package methodwithparameter.assginment1;

import java.util.Scanner;

public class RechargeStatus {
	
	public void checkStatus(int amount) {
		if(amount >= 100) {
			System.out.println("Recharge is Valid.");
		}else {
			System.out.println("Recharge is not Valid.");
		}
	}
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		
		RechargeStatus r = new RechargeStatus();
		
		System.out.println("Enter Recharge Amount :  ");
		int amount = scan.nextInt();
		
		r.checkStatus(amount);
		
		
	}
}
