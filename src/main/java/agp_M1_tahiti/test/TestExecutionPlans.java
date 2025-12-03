package agp_M1_tahiti.test;


import java.util.ArrayList;

import agp_M1_tahiti.api.JdbcPersistence;
import agp_M1_tahiti.api.Jointure;
import entity.AbstractSite;
import entity.Hotel;
import entity.Position;

public class TestExecutionPlans {
	public static long testExecutionPlans1(Jointure jointure) throws Exception {
		long startTime = System.currentTimeMillis();
		
		ArrayList<AbstractSite> sitesNamePlan1 = jointure.JoinTextuelSql_plan1("leisure", "île de Tahiti", 24);
		System.out.println(sitesNamePlan1.size()+" result fond");
		for (AbstractSite site : sitesNamePlan1) {
			System.out.println(site.getId_site()+" "+site.getName());
		}
		long endTime = System.currentTimeMillis();
		long ExecutionTime = endTime - startTime;
		return ExecutionTime;
	}
	
	public static long testExecutionPlans2(Jointure jointure) throws Exception {
		long startTime = System.currentTimeMillis();
		
		ArrayList<AbstractSite> sitesNamePlan2 = jointure.JoinTextuelSql_plan2("leisure", "île de Tahiti", 24);
		System.out.println(sitesNamePlan2.size()+" result fond");
		for (AbstractSite site : sitesNamePlan2) {
			System.out.println(site.getId_site()+" "+site.getName());
		}
//		
		long endTime = System.currentTimeMillis();
		long ExecutionTime = endTime - startTime;
		return ExecutionTime;
	}
	
	public static void main(String[] args) throws Exception {
		Jointure jointure = new Jointure();
		long ExecutionTime1 =  testExecutionPlans1(jointure);
		System.out.println("\n\n");
		long ExecutionTime2 =  testExecutionPlans2(jointure);		
		System.out.println("\n");
		System.out.println("Total elapsed time in execution of Plan 1 is :"+ (ExecutionTime1)+" ms");
		System.out.println("\n");
		System.out.println("Total elapsed time in execution of Plan 2 is :"+ (ExecutionTime2)+" ms");
		
		
		//Test Get Hotels
		JdbcPersistence jdbcPersistence = new JdbcPersistence();
		ArrayList<Hotel> hotels = jdbcPersistence.getHotels(4.1f);
		for (Hotel hotel : hotels) {
			System.out.println(hotel.getId_hotel() +"-"+hotel.getName()+" prix:"+hotel.getPrice()+"€ "+hotel.getStars()+" étoiles");
		}
		//Test Get Positions
		ArrayList<Position> positions  = jdbcPersistence.getPositions();
//		for (Position position : positions) {
//			System.out.println(hotel.getId_hotel() +"-"+hotel.getName()+" prix:"+hotel.getPrice()+"€ "+hotel.getStars()+" étoiles");
//		}
//		

	}
}
