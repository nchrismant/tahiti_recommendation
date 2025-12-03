package test;

import java.util.ArrayList;

import com.ibm.icu.util.HebrewHoliday;
import entity.*;
import junit.framework.*;


import simulation.SimulationUtility;

public class TestSimulationUtility extends TestCase {
	private SimulationUtility utility = new SimulationUtility();
	private ArrayList<Position> positions = new ArrayList<Position>();
	private ArrayList<Hotel> hotels = new ArrayList<Hotel>();
	private ArrayList<AbstractTransport> transports = new ArrayList<>();


	public TestSimulationUtility(){
		for (int i = 0 ; i < 30 ; i++)
			positions.add(new Position(i, i*2, i*3));

		for (int i = 0 ; i < 5 ; i++)
			hotels.add(new Hotel(i, "Ha ! ", i, i*100, i+20));

		//graphe à 8 noeuds
		transports.add(new Boat(1, 0, 1));
		transports.add(new Walk(2, 1, 2));
		transports.add(new Walk(3, 1, 3));
		transports.add(new Bus(4, 2, 4));
		transports.add(new Bus(5, 2, 3));
		transports.add(new Bus(6, 3, 5));
		transports.add(new Bus(7, 4, 5));
		transports.add(new Bus(8, 4, 6));
		transports.add(new Bus(9, 5, 6));
		transports.add(new Boat(10, 6, 7));
	}
	public void testGetPositionByIdSite() {
		HistoricalSite site = new HistoricalSite(1, "yolerap", 4);

		Position position = utility.getPositionById(positions, site);
		Position supposedPosition = new Position(4, 8, 12);

		assertEquals(position.getX(), supposedPosition.getX());
		assertEquals(position.getY(), supposedPosition.getY());

	}

	public void testGetPositionByIdHotel() {
		Hotel hotel = new Hotel(1, "Ha ! ", 3, 100, 21);

		Position position = utility.getPositionById(positions, hotel);
		Position supposedPosition = new Position(21, 21*2, 21*3);

		assertEquals(position.getX(), supposedPosition.getX());
		assertEquals(position.getY(), supposedPosition.getY());

	}

	public void testGetPositionById() {
		int id = 17;

		Position position = utility.getPositionById(positions, 17);
		Position supposedPosition = new Position(17, 17*2, 17*3);

		assertEquals(position.getX(), supposedPosition.getX());
		assertEquals(position.getY(), supposedPosition.getY());

	}

	public void testGenerateHotelInBudget(){
		int budget = 1000;
		int days = 5;

		ArrayList<Hotel> hotelsInBudget = utility.generateHotelsInBudget(budget, days, hotels);

		//Assert list :
		ArrayList<Hotel> supposedList = new ArrayList<>();
		supposedList.add(hotels.get(0));
		supposedList.add(hotels.get(1));

		assertEquals(hotelsInBudget, supposedList);
	}

	public void testGetTransportFromPositions(){
		// generate entry
		Position A = positions.get(5);
		Position B = positions.get(6);
		AbstractTransport transport = utility.getTransportFromPositions(A, B, transports);
		assertEquals(transport, transports.get(8));
	}

	public void testGetHotelFromPosition(){
		Position pos = positions.get(20);
		Position notPos = positions.get(0);
		Hotel hotel = utility.getHotelFromPosition(pos, hotels, positions);
		Hotel notHotel = utility.getHotelFromPosition(notPos, hotels, positions);
		//is a hotel
		assertEquals(hotel, hotels.get(0));
		//isnt a hotel
		assertEquals(notHotel, null);
	}

	public void testIsHotel(){

		// Position (id = 2, x = 2*2, y = 2*3)
		Position position = positions.get(20);
		boolean isHotel = utility.isHotel(position, hotels, positions);
		assertEquals(isHotel, true);
	}
	
	public void testGenerateTransportMatrix() {
		ArrayList<Position> graphPositions = new ArrayList<Position>();

		for (int i = 0 ; i < 8 ; i++)
			graphPositions.add(new Position(i, i*2, i*3));

		int [][] supposedMatrix = {
				{0,15,0,0,0,0,0,0},
				{15,0,1,1,0,0,0,0},
				{0,1,0,5,5,0,0,0},
				{0,1,5,0,0,5,0,0},
				{0,0,5,0,0,5,5,0},
				{0,0,0,5,5,0,5,0},
				{0,0,0,0,5,5,0,15},
				{0,0,0,0,0,0,15,0}
		};


		int [][] transportMatrix = utility.generateTransportMatrix(graphPositions, transports);

		for (int i = 0 ; i < supposedMatrix[0].length  ; i++) {
			for (int j = 0; j < supposedMatrix[0].length ; j++)
				assertEquals(transportMatrix[i][j], supposedMatrix[i][j]);
		}
	}
}
