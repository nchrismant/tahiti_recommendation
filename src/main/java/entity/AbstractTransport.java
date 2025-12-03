package entity;

public abstract class AbstractTransport {
	private int id_transport;
	private int position_a;
	private int position_b;
	public int getId_transport() {
		return id_transport;
	}
	public void setId_transport(int id_transport) {
		this.id_transport = id_transport;
	}
	public int getPosition_a() {
		return position_a;
	}
	public AbstractTransport(int id_transport, int position_a, int position_b) {
		this.id_transport = id_transport;
		this.position_a = position_a;
		this.position_b = position_b;
	}
	public void setPosition_a(int position_a) {
		this.position_a = position_a;
	}
	public int getPosition_b() {
		return position_b;
	}
	public void setPosition_b(int position_b) {
		this.position_b = position_b;
	}
	public abstract int getPrice();
	
}
