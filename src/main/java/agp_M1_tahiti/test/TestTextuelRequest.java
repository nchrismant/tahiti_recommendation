package agp_M1_tahiti.test;

import java.util.ArrayList;
import java.util.Map;


import agp_M1_tahiti.api.TextuelRequest;
import entity.Description;

/**
 * @author achref
 * 
 * here in this class we list all the txt files (the descriptions)
 * index all this files 
 *	then test the search fonction how works with lucene
 */
public class TestTextuelRequest {
	
	public static void main(String[] args) throws Exception{
		TextuelRequest textuelRequest = new TextuelRequest();
		//String [] files =textuelRequest.Listing();
		//textuelRequest.createIndex(files, "./description");
		
		ArrayList<Description> couples = textuelRequest.search("île de Tahiti",5,"./description");
		
		
	  }
	  
}
