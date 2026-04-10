package Chapter2;

import java.net.InetAddress;
public class TestReachability {
public static void main(String[] args) {
	try {
		  // Check if Google is reachable with a timeout of 5 seconds
		boolean isGoogleReachable= InetAddress.getByName("www.google.com").isReachable(5000);
		System.out.println("Is Google reachable? "+isGoogleReachable);
		
		// Check if localhost is reachable with a custom TTL and timeout
        
		boolean isHostReachable= InetAddress.getByName("www.google.com").isReachable(null,0,1000);
//		1:TTL (Time To Live) value, which limits how far packets can travel
		System.out.println("Is Google reachable? "+isHostReachable);
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
}
}
