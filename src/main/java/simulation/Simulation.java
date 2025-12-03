package simulation;

import java.util.ArrayList;

import agp_M1_tahiti.api.JdbcPersistence;
import agp_M1_tahiti.api.Jointure;
import complexEntity.Excursion;
import complexEntity.Offer;
import engine.OfferGenerator;
import entity.AbstractSite;
import entity.AbstractTransport;
import entity.HistoricalSite;
import entity.Hotel;
import entity.LeisureSite;
import entity.Position;
import simulation.OfferGeneratorEntry;

public class Simulation {
	private SimulationEntry simulationEntry;
	private ArrayList<AbstractTransport> transports;
	private ArrayList<Position> positions;
	private ArrayList<Hotel> hotels;
	private ArrayList<AbstractSite> sites;
	
	private OfferGeneratorEntry offerGeneratorEntry;
	private OfferGenerator offerGenerator;
	private ArrayList<Offer> offers = new ArrayList<>();
	
	public ArrayList<Offer> getOffers() {
		return offers;
	}

	private SimulationUtility utility = new SimulationUtility();

	public Simulation() {
	}
	
	public Simulation(SimulationEntry entry) {
		JdbcPersistence jdbc = new JdbcPersistence();
		Jointure jointure = new Jointure();
		
		this.simulationEntry = new SimulationEntry();
		this.simulationEntry.simulateEntry();
		this.hotels = jdbc.getHotels();
		try {
			this.sites = jointure.JoinTextuelSql_plan1(simulationEntry.getActivityType(), simulationEntry.getQuery(), simulationEntry.getDays());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.positions = jdbc.getPositions();
		this.transports = jdbc.getTrasports();
		
	}
	
	
	public void simulate(){
		this.offers = new ArrayList<>();
//		System.out.println("ahhhh");
//		for (Hotel hotel : hotels) {
//			System.out.println(hotel.getId_hotel() +"-"+hotel.getName()+" prix:"+hotel.getPrice()+"€ "+hotel.getStars()+" étoiles");
//		}
		//System.out.println(simulationEntry.toString());
		//System.out.println(sites.toString());
		//System.out.println(positions.toString());	
		// Générer OfferGeneratorEntry - create bean !!!
//		this.generateOfferGeneratorEntry();
		// Exécuter OfferGenerator / stocker les offres
//		OfferGenerator offerGenerator = new OfferGenerator(this.offerGeneratorEntry);
		ArrayList<Excursion> excursions = new ArrayList<>();
        ArrayList<Hotel> hotels = new ArrayList<>();
        ArrayList<AbstractSite> sites = new ArrayList<>();
        ArrayList<AbstractTransport> transports = null;
        
        ArrayList<Hotel> hotels2 = new ArrayList<>();
        ArrayList<AbstractSite> sites2 = new ArrayList<>();
        
      
        AbstractSite site = new HistoricalSite(1, "Grottes de MARAA", 1,2f,"Les grottes de Maraa de Tahiti sont un ensemble de grottes situées sur l'île de Tahiti, dans le territoire français de la Polynésie française. Ces grottes sont formées par l'érosion de la roche volcanique et sont considérées comme un site archéologique important car elles ont été utilisées par les anciens habitants de Tahiti pour des cérémonies religieuses et rituelles. Les grottes de Maraa sont également connues pour leur beauté naturelle, avec des stalactites et des stalagmites uniques ainsi que des cascades d'eau qui s'écoulent à travers les grottes. Il est possible de visiter les grottes de Maraa avec des guides expérimentés pour en savoir plus sur leur histoire et leur signification culturelle.");
        AbstractSite site2 = new HistoricalSite(15, "Belvédère de Taravao", 2,2f,"Le Belvédère de Taravao est un point de vue panoramique situé sur les hauteurs de la ville de Taravao, sur l'île de Tahiti, dans le territoire français de la Polynésie française. Il offre une vue imprenable sur la ville, avec des vues sur les montagnes environnantes, les champs de taro et les rivières. C'est un lieu populaire pour les amateurs de photographie et les amoureux de la nature. Il est également idéal pour admirer les couchers de soleil. Il y a un sentier qui mène jusqu'au belvédère, pour une randonnée agréable et permet de découvrir la nature environnante. Il est possible de garer sa voiture à proximité pour une visite facile.");
        
        AbstractSite site11 = new HistoricalSite(5, "Musée de Tahiti et des Îles - Te Fare", 3,2f,"Te Fare est le Musée de Tahiti et des Îles, situé à Papeete, Tahiti. Il s'agit d'un musée culturel et historique qui présente l'art, la culture et l'histoire des îles de la Société et des îles environnantes de la Polynésie française. Le musée possède une variété d'expositions, comprenant des vêtements traditionnels, des armes et des outils, ainsi que des peintures et des sculptures d'artistes locaux. Le musée accueille également des expositions temporaires et des événements, tels que des ateliers et des conférences. Te Fare vise à promouvoir la compréhension et l'appréciation de la culture et de l'histoire de la Polynésie française.");        
        AbstractSite site22 = new HistoricalSite(12, "Mairie de Papeete", 4,2f,"La mairie de Papeete est le siège de l'administration municipale de la ville de Papeete, située sur l'île de Tahiti, dans le territoire français de la Polynésie française. Elle est responsable de la gestion des affaires locales et de la mise en œuvre des politiques publiques pour améliorer la qualité de vie des citoyens de Papeete. La mairie de Papeete est également un lieu historique et culturel important, où se tiennent régulièrement des expositions, des concerts et d'autres événements. Les services proposés sont l'administration, l'urbanisme, la voirie, les finances, les ressources humaines, etc.");
        sites.add(site);
        sites.add(site2);
        sites.add(site11);
        sites.add(site22);
        
        AbstractSite site3 = new LeisureSite(11, "Place Vai'ete", 5,2f,"Vai'ete est un quartier de la ville de Papeete, situé sur l'île de Tahiti, dans le territoire français de la Polynésie française. Il est connu pour ses plages de sable blanc, ses eaux cristallines et sa vie nocturne animée. Il est également populaire auprès des touristes pour ses nombreux hôtels et resorts, ainsi que pour ses activités nautiques et de plein air.");        
        sites2.add(site3);
        
        Hotel hotel = new Hotel(1, "Penson Te Miti", 2, 67, 25);
        Hotel hotel2 = new Hotel(6, "Le Tahiti by Pearl Resorts", 4, 300, 30);
        hotels.add(hotel);
        hotels.add(hotel2);
        
        Hotel hotel4 = new Hotel(4, "Hilton Hotel Tahiti", 3.5f, 455, 28);
        Hotel hotel5 = new Hotel(10, "Manava Beach Resort & Spa Hotel Moorea", 4, 376, 34);
        hotels2.add(hotel4);
        hotels2.add(hotel5);

        
        
        int price = 67+300;
        
        int price2 = 455+376;
        
        int rating = (int) (2+4+3.5+4)/4;
        
        Excursion excursion = new Excursion(hotels, sites, transports, price);
        
        Excursion excursion2 = new Excursion(hotels2, sites2, transports, price2);
        
        int offerPrice = price+price2;
        
        
        excursions.add(excursion);
        excursions.add(excursion2);
        this.offers.add(new Offer(1,excursions,"Offre la plus intéressante", "Vous découvrirez le musée et plongerez dans la région", offerPrice, rating));
        this.offers.add(new Offer(2,excursions,"Offre intéressante", "Vous parcourerez la zone avec", 1500, 4));
        this.offers.add(new Offer(3,excursions,"Offre moins intéressante", "Vous parcourerez la zone avec", 10000, 3));
//		this.offers = offerGenerator.generateOffers();
	}

	public void falseSimulation(){
		for (Hotel hotel : hotels) {
			System.out.println(hotel.getId_hotel() +"-"+hotel.getName()+" prix:"+hotel.getPrice()+"€ "+hotel.getStars()+" étoiles");
		}
		this.generateOfferGeneratorEntry();
		OfferGenerator offerGenerator = new OfferGenerator(this.offerGeneratorEntry);
		ArrayList<Offer> offers = offerGenerator.generateOffers();
		this.offers = offers;


	}
	
	public SimulationEntry getSimulationEntry() {
		return simulationEntry;
	}

	public void setSimulationEntry(SimulationEntry simulationEntry) {
		this.simulationEntry = simulationEntry;
	}
	
	public void generateOfferGeneratorEntry() {
		JdbcPersistence jdbc = new JdbcPersistence();
		Jointure jointure = new Jointure();
		Hotel startHotel = hotels.get(0);
		ArrayList<Position> positions = this.positions;
		ArrayList<Hotel> hotelHeCouldStay = utility.generateHotelsInBudget(simulationEntry.getBudget(), simulationEntry.getDays(), hotels);
		ArrayList<AbstractSite> sitesHeWillGo = null;
		try {
			sitesHeWillGo = jointure.JoinTextuelSql_plan1(
					simulationEntry.getActivityType(), 
					simulationEntry.getQuery(), 
					simulationEntry.getDays()*simulationEntry.getMaxConfort()*2
					);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ArrayList<AbstractTransport> transports = this.transports;
		ArrayList<AbstractSite> allSites = jdbc.getSites(null, 100, 0);
		int [][] transportMatrix = this.utility.generateTransportMatrix(this.positions, this.transports);
		int days = this.simulationEntry.getDays();
		int budget = this.simulationEntry.getBudget();
		int maxConfort = this.simulationEntry.getMaxConfort();
		this.offerGeneratorEntry = new OfferGeneratorEntry(startHotel, positions, hotelHeCouldStay, sitesHeWillGo, allSites, transportMatrix, days, budget, maxConfort, transports );
	
	}
	
	
}
