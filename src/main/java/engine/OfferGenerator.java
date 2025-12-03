package engine;

import java.util.ArrayList;

import complexEntity.Offer;
import entity.AbstractSite;
import entity.AbstractTransport;
import entity.Hotel;
import entity.Position;

import org.hibernate.secure.JACCConfiguration;
import simulation.OfferGeneratorEntry;
import simulation.Simulation;
import simulation.SimulationUtility;

public class OfferGenerator {
	private OfferGeneratorEntry entry;
	private ArrayList<Offer> offers;
	private SimulationUtility utility = new SimulationUtility();

	public OfferGenerator(){}
	public OfferGenerator(OfferGeneratorEntry entry){
		this.entry = entry;
	}

	public OfferGeneratorEntry getEntry() {
		return entry;
	}

	public ArrayList<Offer> getOffers() {
		return offers;
	}

	
	public ArrayList<Offer> generateOffers(){
		ArrayList<Node> opened = new ArrayList<>();
		ArrayList<Node> closed = new ArrayList<>();
		Hotel startHotel = this.entry.getStartHotel();
		ArrayList<Hotel> hotelHeCouldStay = this.entry.getHotelHeCouldStay();
		ArrayList<AbstractSite> sitesHeWillGo = this.entry.getSitesHeWillGo();
		int [][] transportMatrix = this.entry.getTransportMatrix();
		int counter = 0; // Count number of site visited for 1 excursion.
		ArrayList<Node> finalTrip = new ArrayList<>();
		int maxConfort = entry.getMaxConfort();
		//CAlculer Minimum des distances à vol d'oiseau
		Position startPosition = utility.getPositionById(entry.getPositions(), startHotel);
		float minimalDistance = minimalDistancePositionSite(startPosition, entry.getSitesHeWillGo());


		// h = 1/minimalDistance  
		Node actualNode = new Node(startHotel.getIdPosition(), 0, 1/minimalDistance);// id_position hotel de départ
		closed.add(actualNode);
		int minimalId = actualNode.getIdNode();
		finalTrip.add(actualNode);
		
		// initialisation de variables utiles lol
		float k;
		Node tmpNode = null;
		boolean afternoon = false;
		ArrayList<Hotel> hotelOfTheDay = new ArrayList<Hotel>();
		int dbar = 0;

		while(! sitesHeWillGo.isEmpty()){
			// chercher jusqu'à 2 sites
			if (counter < 2){
				while (! sitesListCountainsId(minimalId, sitesHeWillGo)){
					for (int i = 0 ; i < getMatrixSize(transportMatrix); i++){
						if (transportMatrix[actualNode.getIdNode()][i] != 0) {
							Node targetNode = new Node(i);
							// calculate g : le cout total de déplacement pour arriver jusqu'ici
							// g de actual node 
							float g = actualNode.getG() + calculateG_activite(actualNode, targetNode, entry.getTransports());
							// calculte h : distance entre la position du noeud d'id i et le site objectif le plus proche
							float h = 1/minimalDistancePositionSite(
									utility.getPositionById(entry.getPositions(), i),
									entry.getSitesHeWillGo()
									);
							float f = g + h;
							targetNode.setG(g);
							targetNode.setF(f);
							opened.add(targetNode);
						}
					}
					k = 10000000;
					for (int j = 0 ; j < opened.size() ; j++){
						if(k > opened.get(j).getF()){
							tmpNode = opened.get(j);
							k = opened.get(j).getF();
							minimalId = j;
						}
					}
					closed.add(tmpNode);
					opened.remove(tmpNode);
					actualNode = tmpNode;
				}
			}
			else if(!afternoon) {
				while (!hotelsListCountainsId(minimalId, hotelHeCouldStay)){
					for (int i = 0 ; i < getMatrixSize(transportMatrix); i++){
						if (transportMatrix[actualNode.getIdNode()][i] != 0) {
							Node targetNode = new Node(i);
							// calculate g : le cout total de déplacement pour arriver jusqu'ici
							float g = actualNode.getG() + calculateG_Hotel(actualNode, targetNode, entry.getTransports());
							// calculte h : distance entre la position du noeud d'id i et le site objectif le plus proche
							float h = hValueNodeHotel(utility.getPositionById(entry.getPositions(), i), entry.getHotelHeCouldStay());
							float f = g + h;
							Node newNode = new Node(i, g, f);
							opened.add(newNode);
						}
					}
					k = 10000000;
					for (int j = 0 ; j < opened.size() ; j++){
						if(k > opened.get(j).getF()){
							tmpNode = opened.get(j);
							k = opened.get(j).getF();
							minimalId = j;
						}
					}
					closed.add(tmpNode);
					opened.remove(tmpNode);
					actualNode = tmpNode;
				}
				// il a fini sa matiné !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
				afternoon = true;
				Position hotelPosition = utility.getPositionById(entry.getPositions(), actualNode.getIdNode());
				hotelOfTheDay.add(utility.getHotelFromPosition(hotelPosition, hotelHeCouldStay, entry.getPositions()));
			}
			else {
				while (!hotelsListCountainsId(minimalId, hotelOfTheDay)){
					for (int i = 0 ; i < getMatrixSize(transportMatrix); i++){
						if (transportMatrix[actualNode.getIdNode()][i] != 0) {
							Node targetNode = new Node(i);
							// calculate g : le cout total de déplacement pour arriver jusqu'ici
							float g = actualNode.getG() + calculateG_Hotel(actualNode, targetNode, entry.getTransports());
							// calculte h : distance entre la position du noeud d'id i et le site objectif le plus proche
							float h = hValueNodeHotel(utility.getPositionById(entry.getPositions(), i), entry.getHotelHeCouldStay());
							float f = g + h;
							Node newNode = new Node(i, g, f);
							opened.add(newNode);
						}
					}
					k = 10000000;
					for (int j = 0 ; j < opened.size() ; j++){
						if(k > opened.get(j).getF()){
							tmpNode = opened.get(j);
							k = opened.get(j).getF();
							minimalId = j;
						}
					}

					closed.add(tmpNode);
					opened.remove(tmpNode);
					actualNode = tmpNode;
				}
				hotelOfTheDay.clear();
				afternoon = false;
			}
			
			//trier fermer et récupérer chaine de truc
			ArrayList<Node> resultList = generateResultList(closed, transportMatrix);
			//remove le premier car on ne v eut pas garder le l'hotel de départ. 
			resultList.remove(0);
			finalTrip.addAll(resultList);
			
			if (counter < 2){
				counter ++;
				AbstractSite site = siteToRemove(minimalId, sitesHeWillGo);
				sitesHeWillGo.remove(site);
			}
			else{
				counter = 0;
			} 
			closed.clear();
			opened.clear();
		}

		ArrayList<Offer> allOffers = generateAllOffers(finalTrip);
		return allOffers;
		
	}
	
	
	public ArrayList<Node> generateResultList(ArrayList<Node> nodes, int [][] transportMatrix){
		 ArrayList<Node> finalTrip = new ArrayList<>();
		 finalTrip.addAll(nodes);
		 
		 for(int i = finalTrip.size(); i > 0 ; i--) {
			 if (transportMatrix[finalTrip.get(i).getIdNode()][finalTrip.get(i-1).getIdNode()] == 0) {
				 finalTrip.remove(i-1);
			 }
		 }
		return finalTrip;
	}
	public ArrayList<Offer> generateAllOffers(ArrayList<Node> finalTrip) {
		// TODO Auto-generated method stub
		return null;
	}

	public AbstractSite siteToRemove(int minimalId, ArrayList<AbstractSite> sitesHeWillGo) {
		// TODO Auto-generated method stub
		for (AbstractSite site : sitesHeWillGo){
			if (site.getPosition() == minimalId)
				return site;
		}
		return null;
	}
	
	public float minimalDistancePositionSite(Position position, ArrayList<AbstractSite> sites){
		float minDistance = 1000000;
		float distance;
		AbstractSite actualSite = utility.getSiteFromPosition(position, sites, entry.getPositions());

		for (AbstractSite site : sites) {
			if(!site.equals(actualSite)){
				Position sitePosition = utility.getPositionById(entry.getPositions(), site);
				distance = euclidianDistanceAB(sitePosition, position);
				if (distance < minDistance)
					minDistance = distance;
			}
		}
		return minDistance;
	}
	

	public float hValueNodeHotel(Position position, ArrayList<Hotel> hotels){
		// todo 
		float minDistance = 1000000;
		float distance; 
		float price = 0;
		for (Hotel hotel : hotels) {
			Position hotelPosition = utility.getPositionById(entry.getPositions(), hotel);
			distance = euclidianDistanceAB(hotelPosition, position);
			if (distance < minDistance) {
				minDistance = distance;
				price = hotel.getPrice();
			}
		}
		return price/minDistance;
	}
	
	
	public float calculateG_activite(Node nodeA, Node nodeB, ArrayList<AbstractTransport> transports ){
		AbstractTransport transport = utility.getTransportFromPositions(
				utility.getPositionById(entry.getPositions(), nodeA.getIdNode()), 
				utility.getPositionById(entry.getPositions(), nodeB.getIdNode()), 
				transports
				);
		float distance = euclidianDistanceAB(
				utility.getPositionById(entry.getPositions(), nodeA.getIdNode()),
				utility.getPositionById(entry.getPositions(), nodeB.getIdNode())
				);
		int price = transport.getPrice();
		return price/distance;
	}
	
	//nodeB has to be Hotel Node
	public float calculateG_Hotel(Node nodeA, Node nodeB, ArrayList<AbstractTransport> transports ){
		Position nodeAPosition = utility.getPositionById(entry.getPositions(), nodeA.getIdNode());
		Position nodeBPosition = utility.getPositionById(entry.getPositions(), nodeB.getIdNode());
		AbstractTransport transport = utility.getTransportFromPositions(
				nodeAPosition, 
				nodeBPosition, 
				transports
				);
		float distance = euclidianDistanceAB(
				nodeAPosition,
				nodeBPosition
				);
		int price = 0;
		if (utility.isHotel(nodeBPosition, entry.getHotelHeCouldStay(), entry.getPositions())) {
			Hotel hotel = utility.getHotelFromPosition(nodeBPosition, entry.getHotelHeCouldStay(), entry.getPositions());
			price = hotel.getPrice();
		}
		System.out.println(price);
		System.out.println(transport.getPrice());
		System.out.println(distance);

		return (price + transport.getPrice()) / distance;
	}
	 
	public boolean sitesListCountainsId(int id, ArrayList<AbstractSite> sitesHeWillGo){
		for (AbstractSite site : sitesHeWillGo)
			if(site.getPosition()==id)
				return true;
		return false;
	}
	
	public boolean hotelsListCountainsId(int id, ArrayList<Hotel> hotels){
		for (Hotel hotel : hotels)
			if(hotel.getId_position()==id)
				return true;
		return false;
	}
	
	public int getMatrixSize(int  [][] transportMatrix){
		int size = transportMatrix[0].length;
		return size;
	}
	
	public float euclidianDistanceAB(Position A, Position B) {
		return (float) Math.sqrt(Math.pow(A.getX() - B.getX(), 2) + Math.pow(A.getY() - B.getY(), 2));
	}

	public SimulationUtility getUtility() {
		return utility;
	}

	public void setEntry(OfferGeneratorEntry entry) {
		this.entry = entry;
	}
}
