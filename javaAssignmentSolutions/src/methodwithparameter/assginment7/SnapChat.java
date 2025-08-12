package methodwithparameter.assginment7;

public class SnapChat {

	public void sendSnap(String friendName) {
		System.out.println("Snap Was Sent to " + friendName);
	}
	
	public static void main(String[] args) {
		SnapChat s = new SnapChat();
		s.sendSnap("NK");
	}
}
