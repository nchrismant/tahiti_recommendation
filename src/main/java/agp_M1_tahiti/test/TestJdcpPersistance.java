package agp_M1_tahiti.test;


import java.util.ArrayList;

import agp_M1_tahiti.api.JdbcPersistence;
import agp_M1_tahiti.api.Jointure;
import entity.AbstractSite;
import entity.AbstractTransport;
import entity.Hotel;
import entity.Position;

public class TestJdcpPersistance {	
	public static void main(String[] args) throws Exception {

		
		//Test Get Hotels
		JdbcPersistence jdbcPersistence = new JdbcPersistence();
		
		System.out.println("\n############### HOTELS ####################");
		
		ArrayList<Hotel> hotels = jdbcPersistence.getHotels(2f);
		for (Hotel hotel : hotels) {
			System.out.println("hotel:"+hotel.getId_hotel() +"-"+hotel.getName()+" prix:"+hotel.getPrice()+"€ "+hotel.getStars()+" étoiles");
		}
		
		System.out.println("\n############### POSITIONS ####################");
		
		//Test Get Positions
		ArrayList<Position> positions  = jdbcPersistence.getPositions();
		for (Position position : positions) {
			System.out.println("position:"+position.getId_position() + " x:" + position.getX() + " y:"+position.getY());
		}
		
		System.out.println("\n############### TRANSPORTS ####################");
		
		//Test Get Transports
		ArrayList<AbstractTransport> transports = jdbcPersistence.getTrasports();
		for (AbstractTransport transport : transports  ) {
			System.out.println("A:"+transport.getPosition_a()+" B:"+transport.getPosition_b()+" prix:"+transport.getPrice());
		}
		

	}
}
