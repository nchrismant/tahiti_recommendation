package agp_M1_tahiti.api;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.document.Field;
import org.apache.lucene.document.TextField;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.IndexWriterConfig;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.apache.lucene.search.IndexSearcher;
import org.apache.lucene.search.Query;
import org.apache.lucene.search.TopDocs;
import org.apache.lucene.store.Directory;
import org.apache.lucene.store.FSDirectory;

import com.ibm.icu.impl.UResource.Array;

import entity.Description;

public class TextuelRequest {
	public String[] Listing() {
		FTPClient ftpClient = new FTPClient();
		String [] files = null;
		//Listing (ls) of our online reportory using FTP
        try {
            ftpClient.connect("files.000webhost.com");
            ftpClient.login("achrefghezil", "AGP123456*");

            files = ftpClient.listNames("/public_html/description");
            for (String file : files) {
				System.out.println(file);
			}
            ftpClient.logout();
            ftpClient.disconnect();
        } catch (IOException e) {
            e.printStackTrace();
        }
		return files;
		
		
	}
	public void createIndex(String [] files,String indexLocation) throws Exception {
		// 1. Specifier l'analyseur pour le texte.
	    //    Le meme analyseur est utilisé pour l'indexation et la recherche
		
	    Analyzer analyseur = new StandardAnalyzer();

	    // 2. Creation de l'index
	    Path indexpath = FileSystems.getDefault().getPath(indexLocation); //localisation index
	    Directory index = FSDirectory.open(indexpath);  //création index sur disque
	    
	    IndexWriterConfig config = new IndexWriterConfig(analyseur);
	    IndexWriter w = new IndexWriter(index, config);

	    // 3. Indexation des documents
	    //    Ici on indexe tout les fichiers de discreption
	    	
	    for (String descriptionFile : files) {
	    	if(!descriptionFile.equals(".")||!descriptionFile.equals("..")) {
	    		 try {
	    		URL url = new URL("https://achrefghezil.000webhostapp.com/description/"+descriptionFile);
	            InputStream inputStream = url.openStream();
	            Path tempFile = Files.createTempFile("file", ".txt");
	            
	            Files.copy(inputStream, tempFile,StandardCopyOption.REPLACE_EXISTING);
	            
	            inputStream.close();

	            // Lire le fichier téléchargé à l'aide d'un FileReader
	            FileReader fileReader = new FileReader(tempFile.toString());
	            // Code pour lire le fichier ici...
		    	Document doc = new Document();
		    	doc.add(new Field("nom", descriptionFile , TextField.TYPE_STORED));
		    	doc.add(new Field("contenu", fileReader , TextField.TYPE_NOT_STORED));
		    	w.addDocument(doc);
		    	fileReader.close();
	    		 }catch (IOException e) {
					e.printStackTrace();
				}
	    	}

//   		//indexer les autres documents de la m�me fa�on
		}
  		
   		w.close(); //on ferme le index writer apr�s l'indexation de tous les documents

	}
	
	public ArrayList<Description> search(String reqstr,int MAX_RESULTS,String IndexLocation) throws Exception{
		//int MAX_RESULTS = 100; //nombre max de r�ponses retourn�es
		ArrayList<Description> result =new ArrayList<>();
		
		Analyzer analyseur = new StandardAnalyzer();
		Path indexpath = FileSystems.getDefault().getPath(IndexLocation); //localisation index
		Directory index = FSDirectory.open(indexpath);
    	
		// 4. Interroger l'index
	    DirectoryReader ireader = DirectoryReader.open(index);
	    IndexSearcher searcher = new IndexSearcher(ireader); //l'objet qui fait la recherche dans l'index
	    	
	    //Parsing de la requete en un objet Query
	    //  "contenu" est le champ interrog� par defaut si aucun champ n'est precis�
	    QueryParser qp = new QueryParser("contenu", analyseur); 
	    Query req = qp.parse(reqstr);

	    TopDocs resultats = searcher.search(req, MAX_RESULTS); //recherche
	    
	    // 6. Affichage resultats
	    //System.out.println(resultats.totalHits + " documents correspondent");
	    
	    for(int i=0; i<resultats.scoreDocs.length; i++) {
	    	int docId = resultats.scoreDocs[i].doc;
	    	Document d = searcher.doc(docId);
	    	System.out.println(d.get("nom") + ": score " + resultats.scoreDocs[i].score);
	    	Description description = new Description(resultats.scoreDocs[i].score, d.get("nom"));
	    	result.add(description);
	    }
	    
	    // fermeture seulement quand il n'y a plus besoin d'acceder aux resultats
	    ireader.close();
	    return result;
	}
	
	/**
	 * read the description of a file in our description folder
	 *
	 * @param descriptionFile : the file to read
	 * @return String : return the Description as a string
	 * 
	 */
	public  String readDescription(String id_site) {
		
		
		 try
		    {
			  BufferedReader buff;
			  URL url = new URL("https://achrefghezil.000webhostapp.com/description/"+id_site);
		      buff = new BufferedReader(new InputStreamReader(url.openStream()));
		      
		      StringBuffer sb = new StringBuffer();    
		      String line;
		      while((line = buff.readLine()) != null)
		      {
		        // add a line in the buffer
		        sb.append(line);      
		        sb.append("\n");     
		      }  
		      return sb.toString();
		    }
		    catch(IOException e)
		    {
		    return "pas de description";
		    }
		
	} 
}
