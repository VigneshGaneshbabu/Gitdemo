package corejava.corejava;

public class Interfaceclass implements HotelInterface {//use implements keyword

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		HotelInterface i = new Interfaceclass();
		
		
		i.dosa();
		i.idly();
		i.poori();
		
		Interfaceclass v = new Interfaceclass();//new object should be created for the method inside the class
		v.viki();
		
	}

	
	public void viki() {
		
		
		System.out.println("wikki will win");
		
	}
	
	
	@Override
	public void dosa() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void idly() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void poori() {
		// TODO Auto-generated method stub
		
	}

	


	
}
