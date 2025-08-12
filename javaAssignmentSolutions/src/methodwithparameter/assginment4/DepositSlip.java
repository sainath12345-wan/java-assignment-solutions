package methodwithparameter.assginment4;

public class DepositSlip {
	
	public void printDeposit(int amount) {
		System.out.println("Deposit Amount : " + amount);
	}
	
	public static void main(String[] args) {
		DepositSlip d = new DepositSlip();
		d.printDeposit(5000);
	}

}
