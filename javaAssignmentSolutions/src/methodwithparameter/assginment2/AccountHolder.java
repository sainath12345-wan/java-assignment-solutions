package methodwithparameter.assginment2;

public class AccountHolder {
	
	public void  showName(String name) {
		System.out.println("Account Holder Name : " + name);
	}
	
	public static void main(String[] args) {
		
		AccountHolder a = new AccountHolder();
		a.showName("NK");
	}

}
