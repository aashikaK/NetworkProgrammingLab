package NPLAB;


import java.net.InetAddress;
public class Reachablity_Lab3 {
	public static void main(String[] args) {
		try {
	        
			boolean isHostReachable= InetAddress.getByName("https://swastikcollege.edu.com").isReachable(1000);
			System.out.println("Is Host reachable? "+isHostReachable);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	}


