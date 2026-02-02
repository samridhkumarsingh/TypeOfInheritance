package factory;

public class Robot implements Machine ,Electric{

	@Override
	public void power() {
		// TODO Auto-generated method stub
		System.out.println("Robot uses Electricity");
		
	}

	@Override
	public void operator() {
		// TODO Auto-generated method stub
		System.out.println("Robot Operating");
		
	}
	

}
