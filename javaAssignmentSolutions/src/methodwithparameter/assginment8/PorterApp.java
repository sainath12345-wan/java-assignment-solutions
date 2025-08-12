package methodwithparameter.assginment8;

public class PorterApp {

	public void bookVehicle(String Vehicle) {
		System.out.println("Vehicle booked : " + Vehicle);
	}
	
	public static void main(String[] args) {
		PorterApp p = new PorterApp();
		p.bookVehicle("Tempo");
		
	}
}
