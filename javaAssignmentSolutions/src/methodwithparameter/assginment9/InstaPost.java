package methodwithparameter.assginment9;

public class InstaPost {
	
	public void addCaption(String caption) {
		System.out.println("Caption added : " + caption);
	}
	
	public static void main(String[] args) {
		InstaPost i = new InstaPost();
		
		i.addCaption("Enjoying the sunset!");
	}

}
