package agp_M1_tahiti.api;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import entity.AbstractSite;
import entity.Description;

public class Jointure {
	private JdbcPersistence jdbcPersistence;
	private TextuelRequest textuelRequest ;
	/**
	 * @param type "the type of the sites"
	 * @param searchRequest "the search request"
	 * @param numberOfresult "the maximum number of results"
	 * @return sitesNames "list of sites names how match our typa and the searchRequest"
	 * @throws Exception
	 */
	public Jointure() {
		textuelRequest = new TextuelRequest();
		jdbcPersistence = new JdbcPersistence();
	}
	public void closeConnection() throws SQLException {
		jdbcPersistence.closeConnection();
		jdbcPersistence = new JdbcPersistence();
	}
	
	public ArrayList<AbstractSite>  JoinTextuelSql_plan1(String type,String searchRequest,int numberOfresultMax) throws Exception{
		ArrayList<AbstractSite> Resultsites = new ArrayList<>();
		ArrayList<Description> descriptions = textuelRequest.search(searchRequest,numberOfresultMax,"./description");
		int numberOfSites = jdbcPersistence.getNumberOfSites();
		for (int i = 0; i < numberOfSites; i+=10) {
			
			ArrayList<AbstractSite> sites = jdbcPersistence.getSites(type,i+10,i);//get sites 10 by 10

			for (AbstractSite site : sites) {				
				
				for (Description description : descriptions) {
					
					String file = description.getFile().split(".txt")[0];
					if(file.equals(Integer.toString(site.getId_site()))) { // for each site of the 10 sites in memory we check if it exist in the list of descriptions			
						site.setScore(description.getScore());
						site.setDescription(textuelRequest.readDescription(description.getFile()));
						Resultsites.add(site);//if it exist we add it in the result sites list 
					}
				}
			}
			sites.clear();// remove all the checked sites
		}
		Resultsites.sort((site1, site2) -> Float.compare(site2.getScore(), site1.getScore()));//sort the results by score
		
		return Resultsites;
	}
	public ArrayList<AbstractSite> JoinTextuelSql_plan2(String type,String searchRequest,int numberOfresultMax) throws Exception{
		ArrayList<AbstractSite> sites = new ArrayList<>();
		JdbcPersistence jdbcPersistence = new JdbcPersistence();
		TextuelRequest textuelRequest = new TextuelRequest();
		ArrayList<Description> descriptions = textuelRequest.search(searchRequest,numberOfresultMax,"./description");//(couple (file,score))
		
		for (Description description : descriptions) {
			String file = description.getFile().split(".txt")[0];
			AbstractSite site = jdbcPersistence.getSite(type,file);
			if(site !=null) {
				site.setScore(description.getScore());
				sites.add(site);
			}
			
		}
		return sites;
	}
}
