package methodwithparameter.assginment3;

public class BranchDetails {

	public void showBranch(String branchName) {
		System.out.println("Branch Name : " + branchName);
	}
	
	public static void main(String[] args) {
		BranchDetails b = new BranchDetails();
		b.showBranch("CJC KarveNagar By Kunal Sir.");
	}
}
