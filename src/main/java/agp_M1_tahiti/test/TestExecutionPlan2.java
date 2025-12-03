package agp_M1_tahiti.test;


import java.util.ArrayList;

import agp_M1_tahiti.api.JdbcPersistence;
import agp_M1_tahiti.api.Jointure;
import entity.AbstractSite;
import entity.AbstractTransport;
import entity.Hotel;
import entity.Position;

public class TestExecutionPlan2 {

	public static long testExecutionPlans2(Jointure jointure) throws Exception {
		long startTime = System.currentTimeMillis();
		
		ArrayList<AbstractSite> sites = jointure.JoinTextuelSql_plan2("historical", "île de Tahiti", 30);
//		System.out.println(sites.size()+" sites fond with plan 2");
//		//show the result in the console.
//		for (AbstractSite site : sites) {
//			System.out.println(site.getId_site()+" "+site.getName()+" score:"+site.getScore());
//		}

		long endTime = System.currentTimeMillis();
		long ExecutionTime = endTime - startTime;
		return ExecutionTime;
	}
	
	public static void main(String[] args) throws Exception {
		Jointure jointure = new Jointure();
		
		long ExecutionTime2=0;
		for (int i = 0; i < 50; i++) {
			ExecutionTime2 +=  testExecutionPlans2(jointure);
		}
		
		ExecutionTime2=ExecutionTime2/50;
		
		System.out.println("\n");
		System.out.println("Average execution time in execution of Plan 2 with 50 test is :"+ (ExecutionTime2)+" ms");

	}
}
