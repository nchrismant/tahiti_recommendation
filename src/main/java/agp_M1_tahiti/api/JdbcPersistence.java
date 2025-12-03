package agp_M1_tahiti.api;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import entity.AbstractSite;
import entity.AbstractTransport;
import entity.Boat;
import entity.Bus;
import entity.HistoricalSite;
import entity.Hotel;
import entity.LeisureSite;
import entity.Position;
import entity.Walk;



/**
 * @author kakif
 *
 */
public class JdbcPersistence {
	private static String host = "mysql-agp.alwaysdata.net";
	private static String base = "agp_m1_iisc";
	private static String user = "agp";
	private static String password = "AGP123456*";
	private static String url = "jdbc:mysql://" + host + "/" + base;


	private Connection connection;

	public JdbcPersistence() {
		prepareConnection();
	}
	public void closeConnection() throws SQLException {
		connection.close();
	}
	private void prepareConnection() {
		if (connection == null) {
			try {
				connection = DriverManager.getConnection(url, user, password);
			} catch (Exception e) {
				System.err.println("Connection failed : " + e.getMessage());
			}
		}
	}

	/**
	 * @param type "type of the site"
	 * @return "a map of the (sites and there id) how has this type"
	 */
	public  ArrayList<AbstractSite> getSites(String type,int limit, int offset) {	
		ArrayList<AbstractSite> sites = new ArrayList<>() ;
		try {
			String reqest = null;
			if(type!=null) {
				reqest = "SELECT * FROM sites WHERE type='"+type+"' LIMIT ? OFFSET ?";
			}else {
				reqest = "SELECT * FROM sites LIMIT ? OFFSET ?";
			}
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			preparedStatement.setInt(1, limit);
			preparedStatement.setInt(2, offset);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          String name =  result.getString("name");
   		          int id_site =  result.getInt("id_site");
   		          String ResultType = result.getString("type");
   		          int id_position = result.getInt("id_position");
   		          AbstractSite site = null;
   		          if(ResultType.equals("historical")) {
   		        	site = new HistoricalSite(id_site, name, id_position) ;  
   		          }if(ResultType.equals("leisure")) {
   		        	site = new LeisureSite(id_site, name, id_position) ;
   		          }
   		          sites.add(site);
   		          
   		        }
			  return sites;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		
		
		return sites;
	}
	

	
	/**
	 * @param type "type of the site"
	 * @param id_site "id of the site"
	 * @return "null if there is not a site with this id_site AND this type else return the site"
	 */
	public  AbstractSite getSite(String type,String id_site ) {	
		AbstractSite site = null;
		try {
			String reqest =null;
			if(type!=null) {
				reqest = "SELECT * FROM sites WHERE type='"+type+"' AND id_site="+id_site;
			}else {
				reqest = "SELECT * FROM sites WHERE id_site='"+id_site+"'";
			}
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
		
			while(result.next()) {
 		          String name =  result.getString("name");
 		          int Resultid_site =  result.getInt("id_site");
 		          String ResultType = result.getString("type");
 		          int id_position = result.getInt("id_position");
   		          if(ResultType.equals("historical")) {
   		        	site = new HistoricalSite(Resultid_site, name, id_position) ;  
   		          }if(ResultType.equals("leisure")) {
   		        	site = new LeisureSite(Resultid_site, name, id_position) ;
   		        	
   		          }
   		          
			}
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return site;
	}
	
	
	public  ArrayList<Hotel> getHotels(int prixMax) {	
		ArrayList<Hotel> hotels = new ArrayList<>() ;

		try {
			String reqest   = "SELECT * FROM hotels WHERE price<"+prixMax;
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          String name =  result.getString("name");
   		          int id_hotel =  result.getInt("id_hotel");
   		          Float stars = result.getFloat("stars");
   		          int id_position = result.getInt("id_position");
   		          int price= result.getInt("price");
   		        
   		          Hotel hotel = new Hotel(id_hotel, name, stars,price, id_position);
   		          hotels.add(hotel);
   		        }
			  return hotels;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return hotels;	
	}
	public  ArrayList<Hotel> getHotels() {	
		ArrayList<Hotel> hotels = new ArrayList<>() ;

		try {
			String reqest   = "SELECT * FROM hotels";
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          String name =  result.getString("name");
   		          int id_hotel =  result.getInt("id_hotel");
   		          Float stars = result.getFloat("stars");
   		          int id_position = result.getInt("id_position");
   		          int price= result.getInt("price");
   		        
   		          Hotel hotel = new Hotel(id_hotel, name, stars,price, id_position);
   		          hotels.add(hotel);
   		        }
			  return hotels;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return hotels;	
	}
	public  ArrayList<Hotel> getHotels(int prixMin,int prixMax) {	
		ArrayList<Hotel> hotels = new ArrayList<>() ;

		try {
			String selectDescription   = "SELECT * FROM hotels WHERE price>"+prixMin+" AND price<"+prixMax;
			PreparedStatement preparedStatement = connection.prepareStatement(selectDescription);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          String name =  result.getString("name");
   		          int id_hotel =  result.getInt("id_hotel");
   		          Float stars = result.getFloat("stars");
   		          int id_position = result.getInt("id_position");
   		          int price= result.getInt("price");
   		        
   		          Hotel hotel = new Hotel(id_hotel, name, stars,price, id_position);
   		          hotels.add(hotel);
   		        }
			  return hotels;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return hotels;	
	}
	
	public  ArrayList<Hotel> getHotels(int prixMin,int prixMax,float starsMin) {	
		ArrayList<Hotel> hotels = new ArrayList<>() ;

		try {
			String reqest   = "SELECT * FROM hotels WHERE stars>'"+starsMin+"' AND price>"+prixMin+" AND price<"+prixMax;
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          String name =  result.getString("name");
   		          int id_hotel =  result.getInt("id_hotel");
   		          Float stars = result.getFloat("stars");
   		          int id_position = result.getInt("id_position");
   		          int price= result.getInt("price");
   		        
   		          Hotel hotel = new Hotel(id_hotel, name, stars,price, id_position);
   		          hotels.add(hotel);
   		        }
			  return hotels;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return hotels;	
	}
	public  ArrayList<Hotel> getHotels(float starsMin) {	
		ArrayList<Hotel> hotels = new ArrayList<>() ;

		try {
			String reqest   = "SELECT * FROM hotels WHERE stars BETWEEN "+starsMin+" AND 6";
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          String name =  result.getString("name");
   		          int id_hotel =  result.getInt("id_hotel");
   		          Float stars = result.getFloat("stars");
   		          int id_position = result.getInt("id_position");
   		          int price= result.getInt("price");
   		        
   		          Hotel hotel = new Hotel(id_hotel, name, stars,price, id_position);
   		          hotels.add(hotel);
   		        }
			  return hotels;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return hotels;	
	}
	public  ArrayList<Hotel> getHotels(int  prixMax,float starsMin) {	
		ArrayList<Hotel> hotels = new ArrayList<>() ;

		try {
			String reqest   = "SELECT * FROM hotels WHERE stars BETWEEN "+starsMin+" AND 6 AND price<"+prixMax;
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          String name =  result.getString("name");
   		          int id_hotel =  result.getInt("id_hotel");
   		          Float stars = result.getFloat("stars");
   		          int id_position = result.getInt("id_position");
   		          int price= result.getInt("price");
   		        
   		          Hotel hotel = new Hotel(id_hotel, name, stars,price, id_position);
   		          hotels.add(hotel);
   		        }
			  return hotels;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return hotels;	
	}
	
	public  ArrayList<Position> getPosition(int id_position) {	
		ArrayList<Position> positions = new ArrayList<>() ;

		try {
			String reqest   = "SELECT * FROM positions WHERE id_position="+id_position;
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          int ResultId_position =  result.getInt("id_position");
   		          int x = result.getInt("x");
   		          int y= result.getInt("y");
   		          
   		          Position position = new Position(ResultId_position,x, y);
   		          positions.add(position);
   		        }
			  return positions;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return positions;	
	}
	
	public  ArrayList<Position> getPositions() {	
		ArrayList<Position> positions = new ArrayList<>() ;

		try {
			String reqest   = "SELECT * FROM positions";
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          int ResultId_position =  result.getInt("id_position");
   		          int x = result.getInt("x");
   		          int y= result.getInt("y");
   		          
   		          Position position = new Position(ResultId_position,x, y);
   		          positions.add(position);
   		        }
			  return positions;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return positions;	
	}
	
	public  ArrayList<AbstractTransport> getTrasports() {	
		ArrayList<AbstractTransport> transports = new ArrayList<>() ;

		try {
			String reqest   = "SELECT * FROM transports";
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          int id_transport =  result.getInt("id_transport");
   		          int position_a = result.getInt("position_a");
   		          int position_b= result.getInt("position_b");
   		          String type = result.getString("type");
   		          AbstractTransport transport = null;
   		          switch (type) {
   		        	  case "bus":
   		        		  transport = new Bus(id_transport, position_a, position_b);
   		        		  break;
   		        	  case "walk":
   		        		  transport = new Walk(id_transport, position_a, position_b);
   		        		  break;
   		        	  case "boat":
   		        		  transport = new Boat(id_transport, position_a, position_b);
   		        		  break;
   		          }
   		          transports.add(transport);
   		        }
			  return transports;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return transports;	
	}
	public  ArrayList<AbstractTransport> getTrasport(int id_position) {	
		ArrayList<AbstractTransport> transports = new ArrayList<>() ;

		try {
			String reqest   = "SELECT * FROM transports WHERE position_a="+id_position+" OR position_b"+id_position;
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			  while (result.next()) {
   		          int id_transport =  result.getInt("id_transport");
   		          int position_a = result.getInt("position_a");
   		          int position_b= result.getInt("position_b");
   		          String type = result.getString("type");
   		          AbstractTransport transport = null;
   		          switch (type) {
   		        	  case "bus":
   		        		  transport = new Bus(id_transport, position_a, position_b);
   		        		  break;
   		        	  case "walk":
   		        		  transport = new Walk(id_transport, position_a, position_b);
   		        		  break;
   		        	  case "boat":
   		        		  transport = new Boat(id_transport, position_a, position_b);
   		        		  break;
   		          }
   		          transports.add(transport);
   		        }
			  return transports;
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return transports;	
	}
	public int getNumberOfSites() {
		int numberOfSites = 0;
		try {
			String reqest   = "SELECT count(*) as numberOfSites FROM sites";
			PreparedStatement preparedStatement = connection.prepareStatement(reqest);
			ResultSet result = preparedStatement.executeQuery();
			
			result.next();
			numberOfSites = result.getInt("numberOfSites");

			preparedStatement.close();
   
		}catch (SQLException se) {
			System.err.println(se.getMessage());
		}
		return numberOfSites;	
	}
}
