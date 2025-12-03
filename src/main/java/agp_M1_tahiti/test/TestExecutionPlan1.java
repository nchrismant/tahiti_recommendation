package agp_M1_tahiti.test;


import java.util.ArrayList;

import agp_M1_tahiti.api.JdbcPersistence;
import agp_M1_tahiti.api.Jointure;
import entity.AbstractSite;
import entity.AbstractTransport;
import entity.Hotel;
import entity.Position;

public class TestExecutionPlan1 {
	public static long testExecutionPlans1(Jointure jointure) throws Exception {
		long startTime = System.currentTimeMillis();
		
		ArrayList<AbstractSite> sites= jointure.JoinTextuelSql_plan1("historical", "île de Tahiti", 50);
		//show the results
//		System.out.println(sites.size()+" sites fond with paln 1");
//		for (AbstractSite site : sites) {
//			System.out.println(site.getId_site()+" "+site.getName()+" score:"+site.getScore());
//		}
		long endTime = System.currentTimeMillis();
		long ExecutionTime = endTime - startTime;
		return ExecutionTime;
	}
	
	public static void main(String[] args) throws Exception {
		Jointure jointure = new Jointure();
		long ExecutionTime1=0;
		for (int i = 0; i < 50; i++) {
			ExecutionTime1 +=  testExecutionPlans1(jointure);
		}
		
		ExecutionTime1=ExecutionTime1/50;

		System.out.println("\n");
		System.out.println("Average execution time in execution of Plan 1 with 50 test is :"+ (ExecutionTime1)+" ms");
		
		


	}
}
