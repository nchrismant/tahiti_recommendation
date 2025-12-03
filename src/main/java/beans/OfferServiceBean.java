package beans;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;

import complexEntity.Excursion;
import complexEntity.Offer;
import entity.AbstractSite;
import entity.AbstractTransport;
import entity.HistoricalSite;
import entity.Hotel;
import entity.LeisureSite;
import simulation.Simulation;

@ManagedBean
@ApplicationScoped
public class OfferServiceBean {

    private List<Offer> offers;
    
    


    @PostConstruct
    public void init(EntryBean entryBean) {
        offers = new ArrayList<>();
        Simulation simulation = entryBean.getSimulation();
        offers = simulation.getOffers();
//        ArrayList<Excursion> excursions = new ArrayList<>();
//        ArrayList<Hotel> hotels = new ArrayList<>();
//        ArrayList<AbstractSite> sites = new ArrayList<>();
//        ArrayList<AbstractTransport> transports = null;
//        
//        ArrayList<Hotel> hotels2 = new ArrayList<>();
//        ArrayList<AbstractSite> sites2 = new ArrayList<>();
//        
//      
//        AbstractSite site = new HistoricalSite(1, "Site 1", 1,2f,"Test test test");
//        AbstractSite site2 = new HistoricalSite(2, "Site 2", 2,2f,"Test test");
//        
//        AbstractSite site11 = new HistoricalSite(3, "Site 3", 3,2f,"Test te test");        
//        AbstractSite site22 = new HistoricalSite(4, "Site 4", 4,2f,"Test st test");
//        sites.add(site);
//        sites.add(site2);
//        sites.add(site11);
//        sites.add(site22);
//        
//        AbstractSite site3 = new LeisureSite(5, "Site 1000", 5,2f,"Test test test");        
//        sites2.add(site3);
//        
//        Hotel hotel = new Hotel(1, "Hotel 100", 5, 60, 4);
//        Hotel hotel2 = new Hotel(2, "Hotel 2", 4, 420, 3);
//        hotels.add(hotel);
//        hotels.add(hotel2);
//        
//        Hotel hotel4 = new Hotel(3, "Hotel 2", 5, 200, 4);
//        Hotel hotel5 = new Hotel(4, "Hotel 20", 4, 42, 3);
//        hotels2.add(hotel4);
//        hotels2.add(hotel5);
//
//        
//        
//        int price = 900;
//        
//        int price2 = 282;
//        
//        Excursion excursion = new Excursion(hotels, sites, transports, price);
//        
//        Excursion excursion2 = new Excursion(hotels2, sites2, transports, price2);
//        
//        
//        excursions.add(excursion);
//        excursions.add(excursion2);
//        offers.add(new Offer(1,excursions,"Offre la plus intéressante", "Vous découvrirez le musée et plongerez dans la région", 1182, 5));
//        offers.add(new Offer(2,excursions,"Offre intéressante", "Vous parcourerez la zone avec", 1500, 4));
//        offers.add(new Offer(3,excursions,"Offre moins intéressante", "Vous parcourerez la zone avec", 1800, 3));
    }

    public List<Offer> getOffers() {
        return new ArrayList<>(offers);
    }

    public List<Offer> getOffers(int size) {

        if (size > offers.size()) {
            List<Offer> randomList = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                randomList.add(offers.get(i));
            }

            return randomList;
        }

        else {
            return new ArrayList<>(offers.subList(0, size));
        }

    }
}
