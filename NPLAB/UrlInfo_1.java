package NPLAB;

import java.net.URL;

public class UrlInfo_1 {

	    public static void main(String[] args) {
	        try {

	            URL url = new URL("https://swastik.com/docs/resource.html?user=admin&action=view");
	            
	            System.out.println("Protocol: " + url.getProtocol());
	            System.out.println("Port: " + url.getAuthority());    
	            
	            System.out.println("Protocol: " + url.getPath());
	            
	            System.out.println("Protocol: " + url.getQuery());
	            

	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	

	
}
