package entity;

public class Walk extends AbstractTransport{

	public Walk(int id_transport, int position_a, int position_b) {
		super(id_transport, position_a, position_b);
	}

	@Override
	public int getPrice() {
		return 1;
	}

}
