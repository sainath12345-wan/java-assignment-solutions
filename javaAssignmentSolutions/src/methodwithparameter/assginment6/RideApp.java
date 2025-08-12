package methodwithparameter.assginment6;

public class RideApp {
	
	public void bookRide(String location) {
		System.out.println("Destination Location : " + location);
	}
	
	public static void main(String[] args) {
		RideApp r = new RideApp();
		r.bookRide("Airport");
	}

}
