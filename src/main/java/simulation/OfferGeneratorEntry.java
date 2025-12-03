package simulation;

import java.util.ArrayList;
import java.util.Arrays;

import entity.AbstractSite;
import entity.AbstractTransport;
import entity.Hotel;
import entity.Position;

public class OfferGeneratorEntry {
	private Hotel startHotel;
	private ArrayList<Position> positions;
	private ArrayList<Hotel> hotelHeCouldStay;
	private ArrayList<AbstractSite> sitesHeWillGo;
	private ArrayList<AbstractSite> allSites;
	private ArrayList<AbstractTransport> transports;
	private int [][] transportMatrix;
	private int days;
	private int budget;
	private int maxConfort;
	
	public OfferGeneratorEntry(){
		//create spring bean to define 
	}
	

	public OfferGeneratorEntry(Hotel startHotel, ArrayList<Position> positions, ArrayList<Hotel> hotelHeCouldStay,
			ArrayList<AbstractSite> sitesHeWillGo, ArrayList<AbstractSite> allSites, int[][] transportMatrix, int days,
			int budget, int maxConfort, ArrayList<AbstractTransport> transports) {
		super();
		this.startHotel = startHotel;
		this.positions = positions;
		this.hotelHeCouldStay = hotelHeCouldStay;
		this.sitesHeWillGo = sitesHeWillGo;
		this.allSites = allSites;
		this.transportMatrix = transportMatrix;
		this.days = days;
		this.budget = budget;
		this.maxConfort = maxConfort;
		this.transports = transports;
	}


	public ArrayList<Position> getPositions() {
		return positions;
	}


	public ArrayList<AbstractSite> getAllSites() {
		return allSites;
	}


	public Hotel getStartHotel() {
		return startHotel;
	}

	public ArrayList<Hotel> getHotelHeCouldStay() {
		return hotelHeCouldStay;
	}

	public ArrayList<AbstractSite> getSitesHeWillGo() {
		return sitesHeWillGo;
	}

	public int[][] getTransportMatrix() {
		return transportMatrix;
	}

	public int getDays() {
		return days;
	}

	public int getBudget() {
		return budget;
	}

	public int getMaxConfort() {
		return maxConfort;
	}


	public ArrayList<AbstractTransport> getTransports() {
		return transports;
	}

	@Override
	public String toString() {
		return "OfferGeneratorEntry{" +
				"startHotel=" + startHotel +
				", positions=" + positions +
				", hotelHeCouldStay=" + hotelHeCouldStay +
				", sitesHeWillGo=" + sitesHeWillGo +
				", allSites=" + allSites +
				", transports=" + transports +
				", transportMatrix=" + Arrays.toString(transportMatrix) +
				", days=" + days +
				", budget=" + budget +
				", maxConfort=" + maxConfort +
				'}';
	}
}
