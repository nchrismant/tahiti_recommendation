package simulation;

import java.util.ArrayList;

import entity.AbstractSite;
import entity.AbstractTransport;
import entity.Hotel;
import entity.Position;

public class SimulationUtility {
	//graphe ou matrice de déplacement possibles
	public int [][] generateTransportMatrix(ArrayList<Position> positions, ArrayList<AbstractTransport> transports ){
		// autant de noeuds que d'objets donc de positions
		int matrix_size = positions.size();
		int transportMatrix[][] = new int[matrix_size][matrix_size];
		for(int i = 0; i<matrix_size; i++) {
			for(int j = 0; j<matrix_size; j++ ) {
				transportMatrix[i][j] = 0;
			}
		}

		int pointA, pointB;
		for(int i = 0; i<transports.size(); i++) {
			pointA = transports.get(i).getPosition_a();
			pointB = transports.get(i).getPosition_b();
			
			// faire que ca peut changer en fonction du transport ( c'est le prix du transport)
			transportMatrix[pointA][pointB] = transports.get(i).getPrice();
			transportMatrix[pointB][pointA] = transports.get(i).getPrice();
		}
		
		//return transportMatrix;
		return transportMatrix;
	}
	
	
	public Position getPositionById(ArrayList<Position> positions, AbstractSite site ) {
		for (Position position: positions) {
			if(site.getPosition() == position.getId_position())
				return position;
		}
		return null;
	}
	
	public Position getPositionById(ArrayList<Position> positions, Hotel hotel) {
		for (Position position: positions) {
			if(hotel.getId_position() == position.getId_position())
				return position;
		}
		return null;
	}
	
	public Position getPositionById(ArrayList<Position> positions, int id) {
		for (Position position: positions) {
			if(id == position.getId_position())
				return position;
		}
		return null;
	}
	
	public ArrayList<Hotel> generateHotelsInBudget(int budget, int days, ArrayList<Hotel> hotels){
		ArrayList<Hotel> budgetHotels = new ArrayList<>();
		float oneDayBudget = budget/days;
		for (Hotel hotel : hotels) {
			if (hotel.getPrice() < oneDayBudget)
				budgetHotels.add(hotel);
		}
		return budgetHotels;
	}
	
	public AbstractTransport getTransportFromPositions(Position A, Position B, ArrayList<AbstractTransport> transports) {
		for (AbstractTransport transport : transports) {
			if (A.getId_position() == transport.getPosition_a() && B.getId_position() == transport.getPosition_b() || A.getId_position() == transport.getPosition_b() && B.getId_position() == transport.getPosition_a())
				return transport;
		}
		return null;
	}
	
	public Hotel getHotelFromPosition(Position position, ArrayList<Hotel> hotels, ArrayList<Position> positions) {
		for (Hotel hotel: hotels) {
			if (position.equals(getPositionById(positions, hotel.getId_position())))
				return hotel;
		}
		return null;
	}

	public AbstractSite getSiteFromPosition(Position position, ArrayList<AbstractSite> sites, ArrayList<Position> positions) {
		for (AbstractSite site: sites) {
			if (position.equals(getPositionById(positions, site.getPosition())))
				return site;
		}
		return null;
	}
	
	public boolean isHotel(Position position, ArrayList<Hotel> hotels, ArrayList<Position> positions) {
		for (Hotel hotel: hotels) {
			if (position.equals(getPositionById(positions, hotel.getId_position())))
				return true;
		}
		return false;
	}

}
