package complexEntity;
import java.util.ArrayList;

import entity.Hotel;
import entity.AbstractSite;
import entity.AbstractTransport;


public class Excursion {
	private ArrayList<Hotel> hotels;
	private ArrayList<AbstractSite> sites;
	private ArrayList<AbstractTransport> transports;
	private int price;
	
	
	public Excursion(ArrayList<Hotel> hotels, ArrayList<AbstractSite> sites, ArrayList<AbstractTransport> transports,
			int price) {
		super();
		this.hotels = hotels;
		this.sites = sites;
		this.transports = transports;
		this.price = price;
	}
	
	

	public ArrayList<Hotel> getHotels() {
		return hotels;
	}



	public void setHotels(ArrayList<Hotel> hotels) {
		this.hotels = hotels;
	}



	public ArrayList<AbstractSite> getSites() {
		return sites;
	}



	public void setSites(ArrayList<AbstractSite> sites) {
		this.sites = sites;
	}



	public ArrayList<AbstractTransport> getTransports() {
		return transports;
	}



	public void setTransports(ArrayList<AbstractTransport> transports) {
		this.transports = transports;
	}



	public int getPrice() {
		return price;
	}



	public void setPrice(int price) {
		this.price = price;
	}



	private void definePrice(){
		//todo
		int price = 0;
		this.price = price;
	}
	
	public void supp() {
		this.sites.remove(0);
		this.sites.remove(1);
	}
}
