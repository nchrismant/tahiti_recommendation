package entity;

public class Boat extends AbstractTransport{

	public Boat(int id_transport, int position_a, int position_b) {
		super(id_transport, position_a, position_b);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		return 15;
	}
	
	
}
