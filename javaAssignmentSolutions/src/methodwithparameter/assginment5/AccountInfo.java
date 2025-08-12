package methodwithparameter.assginment5;

public class AccountInfo {

	public void displayAccountNumber(long accountNumber) {
		System.out.println("Account Number : " + accountNumber);
	}
	
	public static void main(String[] args) {
		AccountInfo a = new AccountInfo();
		a.displayAccountNumber(9876543234555l);
	}
}
