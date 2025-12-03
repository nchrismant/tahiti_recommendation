package entity;

public class Bus extends AbstractTransport {

	public Bus(int id_transport, int position_a, int position_b) {
		super(id_transport, position_a, position_b);
	}

	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		return 5;
	}

	
}
