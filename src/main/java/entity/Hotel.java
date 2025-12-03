package entity;

public class Hotel {
	private int id_hotel;
	private int price;
	private float stars;
	private String name;
	private int id_position;
	
	public Hotel(int id_hotel,String name, float stars, int price, int id_position) {
		super();
		this.id_hotel=id_hotel;
		this.price = price;
		this.stars = stars;
		this.name = name;
		this.id_position = id_position;
	}

	
	public int getId_position() {
		return id_position;
	}

	public int getId_hotel() {
		return id_hotel;
	}

	public int getPrice() {
		return price;
	}

	public float getStars() {
		return stars;
	}

	public String getName() {
		return name;
	}

	public int getIdPosition() {
		return id_position;
	}
	
	public void setId_position(int id_position) {
		this.id_position = id_position;
	}

	public void setId_hotel(int id_hotel) {
		this.id_hotel = id_hotel;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public void setStars(float stars) {
		this.stars = stars;
	}

	public void setName(String name) {
		this.name = name;
	}

	
	
}
