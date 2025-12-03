package test;

import engine.Node;
import engine.OfferGenerator;
import entity.*;
import simulation.OfferGeneratorEntry;
import simulation.Simulation;
import simulation.SimulationEntry;
import simulation.SimulationUtility;

import java.util.ArrayList;

import junit.framework.*;

public class TestOfferGenerator extends TestCase {

    private SimulationUtility utility = new SimulationUtility();
    private ArrayList<Position> positions = new ArrayList<Position>();
    private ArrayList<Hotel> hotels = new ArrayList<Hotel>();
    private ArrayList<AbstractSite> sites = new ArrayList<>();
    private ArrayList<AbstractTransport> transports = new ArrayList<>();
    private ArrayList<Hotel> hotelHeCouldStay = new ArrayList<>();
    private int [][] transportMatrix;
    OfferGeneratorEntry offerGeneratorEntry = new OfferGeneratorEntry();
    OfferGenerator offerGenerator = new OfferGenerator();

    public TestOfferGenerator(){
        positions.add(new Position(0, 1, 3));
        positions.add(new Position(1, 3, 1));
        positions.add(new Position(2, 5, 4));
        positions.add(new Position(3, 7, 1));
        positions.add(new Position(4, 3, 9));
        //2 hotels
        positions.add(new Position(5, 3, 5));
        positions.add(new Position(6, 1, 1));

        sites.add(new HistoricalSite(1, "musee", 0));
        sites.add(new HistoricalSite(1, "cimetiere", 1));
        sites.add(new HistoricalSite(1, "montagne", 2));
        sites.add(new LeisureSite(1, "surf", 3));
        sites.add(new LeisureSite(1, "aquaponé", 4));

        hotels.add(new Hotel(1, "A ! ", 1, 100, 5));
        hotels.add(new Hotel(2, "B ! ", 2, 200, 6));
        //hotels.add(new Hotel(3, "C ! ", 3, 300, 8));
        //hotels.add(new Hotel(4, "D ! ", 4, 400, 9));
        //hotels.add(new Hotel(5, "E ! ", 5, 500, 10));

        //graphe à 8 noeuds
        transports.add(new Walk(1, 0, 1));
        transports.add(new Walk(2, 0, 2));
        transports.add(new Bus(3, 0, 3));
        transports.add(new Walk(4, 1, 6));
        transports.add(new Bus(5, 1, 3));
        transports.add(new Walk(6, 2, 5));
        transports.add(new Bus(7, 2, 3));
        transports.add(new Boat(8, 3, 4));

        transportMatrix = utility.generateTransportMatrix(positions, transports);

        hotelHeCouldStay.add(hotels.get(0));

        ArrayList<AbstractSite> sitesHeWillGo = new ArrayList<>();
        sitesHeWillGo.add(sites.get(0));
        sitesHeWillGo.add(sites.get(3));
        sitesHeWillGo.add(sites.get(4));
        int days = 2;
        int budget = 800;
        int maxConfort = 2;

        this.offerGeneratorEntry = new OfferGeneratorEntry(
                hotels.get(0),
                positions,
                hotelHeCouldStay,
                sitesHeWillGo,
                sites,
                transportMatrix,
                days,
                budget,
                maxConfort,
                transports
        );

        this.offerGenerator.setEntry(offerGeneratorEntry);

    }
    public void testGenerateResultList(){
        ArrayList<Node> closedNodes = new ArrayList<>();
        // Node( id (id_position, g, f  ) f = g+h
        closedNodes.add(new Node(0 , 1,2));
        closedNodes.add(new Node(1 , 2,3));
        closedNodes.add(new Node(2 , 3,4));
        closedNodes.add(new Node(3 , 4,5));
        closedNodes.add(new Node(4 , 5,6));
        closedNodes.add(new Node(5 , 6,7));
        closedNodes.add(new Node(6 , 7,8));
        //todo fefe
    }

    public void testEuclidianDistanceAB(){
        Position A = positions.get(1);
        Position B = positions.get(3);
        float distance = offerGenerator.euclidianDistanceAB(A,B);
        float target = 4.0F;
        assertEquals(distance, target);
    }

    public void testGetMatrixSize(){
        assertEquals(positions.size(), offerGenerator.getMatrixSize(transportMatrix));
    }

    public void testHotelsListCountainsId(){
        assertEquals(true, offerGenerator.hotelsListCountainsId(3, hotelHeCouldStay));
        assertEquals(false, offerGenerator.hotelsListCountainsId(10, hotelHeCouldStay));
    }

    public void testSitesListCountainsId(){
        assertEquals(true, offerGenerator.sitesListCountainsId(3, sites));
        assertEquals(false, offerGenerator.sitesListCountainsId(100, sites));

    }

    public void testCalculateG_Hotel(){
        Node A = new Node(2);
        Node B = new Node(5);
        Position nodeAPosition = utility.getPositionById(positions, A.getIdNode());
        Position nodeBPosition = utility.getPositionById(positions, B.getIdNode());
        Hotel hotel = utility.getHotelFromPosition(nodeBPosition, hotelHeCouldStay, positions);
        int hotelPrice = hotel.getPrice();

        AbstractTransport transport = utility.getTransportFromPositions(
                nodeAPosition,
                nodeBPosition,
                transports
        );

        int transportPrice = transport.getPrice();

        float distance = offerGenerator.euclidianDistanceAB(
                utility.getPositionById(positions, A.getIdNode()),
                utility.getPositionById(positions, B.getIdNode()));
        float G = offerGenerator.calculateG_Hotel(A, B, transports);

        System.out.println(hotelPrice);
        System.out.println(transportPrice);
        System.out.println(distance);
        assertEquals((hotelPrice + transportPrice) / distance, G);
    }

    public void testCalculateG_activite(){
        Node A = new Node(0);
        Node B = new Node(3);
        Position Aposition = utility.getPositionById(positions, A.getIdNode());
        Position Bposition = utility.getPositionById(positions, B.getIdNode());

        float distance = offerGenerator.euclidianDistanceAB(Aposition, Bposition);
        AbstractTransport transport = utility.getTransportFromPositions(Aposition, Bposition, transports);

        float target = transport.getPrice()/distance;
        assertEquals(target, offerGenerator.calculateG_activite(A, B, transports));
    }

    public void testHValueNodeHotel(){
        Node A = new Node(1);
        Node B = new Node(6);
        Position Aposition = utility.getPositionById(positions, A.getIdNode());
        Position Bposition = utility.getPositionById(positions, B.getIdNode());

        float distance = offerGenerator.euclidianDistanceAB(Aposition, Bposition); // 2
        int price = hotels.get(1).getPrice(); // 200
        float target = price/distance;
        assertEquals(target, offerGenerator.hValueNodeHotel(Aposition, hotels));
    }

    public void testMinimalDistanceBetweenStartAndActivities(){
        Position position = positions.get(0);
        float supposedDistance = (float) (2*Math.sqrt(2));

        assertEquals(supposedDistance, offerGenerator.minimalDistancePositionSite(position, sites));
    }

    public void testSiteToRemove(){
        AbstractSite target = sites.get(0);
        AbstractSite result = offerGenerator.siteToRemove(0, sites);
        assertEquals(target, result);
    }
    
    public static void main(String [] args){
        System.out.println("ahh");
        SimulationEntry entry = new SimulationEntry( 4,  3000,  "ile de tahiti",  2,  "historical");
        Simulation simu = new Simulation(entry);
        simu.falseSimulation();
    }
}
