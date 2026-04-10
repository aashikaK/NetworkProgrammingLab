package Chapter5;

import java.io.IOException;
import java.net.URLConnection;
import java.net.URL;

public class ConfiguringConnectionExample {
public static void main(String[] args) {
	try {
		URL url= new URL("http://www.facebook.com");
		URLConnection con= url.openConnection();
		System.out.println("URL: " +con.getURL());
		System.out.println("Allow user Interaction: " + con.getAllowUserInteraction());
		System.out.println("Do Output: "+con.getDoOutput());
		System.out.println("Use Cache: "+con.getUseCaches()+"\n");
		
		con.setAllowUserInteraction(true);
		con.setDoOutput(true);
		con.setUseCaches(false);
		
		System.out.println("After Configuration: ");
		System.out.println("Allow user Interaction: " + con.getAllowUserInteraction());
		System.out.println("Do Output: "+con.getDoOutput());
		System.out.println("Use Cache: "+con.getUseCaches()+"\n");
		
		con.connect();
	}
	catch(IOException e) {
//		System.out.println(e.getMessage());
		e.printStackTrace();
	}
}
}


//setvsaddRequestProperty
//