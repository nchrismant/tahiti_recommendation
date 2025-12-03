package complexEntity;
import java.io.Serializable;
import java.util.ArrayList;

public class Offer implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ArrayList<Excursion> excursions;
	private int total_price;
	private String name;
	private String description;
	private int rating;
	
	/*Number like an id used to create dialog modals for more info offers*/
	private int number;
	
	public Offer(int number, ArrayList<Excursion> excursions, String name, String description, int total_price, int rating) {
		super();
		this.number = number;
		this.excursions = excursions;
		this.name = name;
		this.description = description;
		this.total_price = total_price;
		this.rating = rating;
	}

	public ArrayList<Excursion> getExcursions() {
		return excursions;
	}

	public void setExcursions(ArrayList<Excursion> excursions) {
		this.excursions = excursions;
	}

	public int getTotal_price() {
		return total_price;
	}

	public void setTotal_price(int total_price) {
		this.total_price = total_price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}
	
	
	
	
	
	
	
	
}
