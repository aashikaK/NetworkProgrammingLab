package lab;

import java.net.InetAddress;

public class checkAddressType_aashika {
	 public static void main(String[] args) {
	        try {
	            InetAddress ip = InetAddress.getByName("255.234.180.23");

	            System.out.println("IP Address: " + ip.getHostAddress());

	            if (ip.isAnyLocalAddress()) {
	                System.out.println("Type: Any Local Address");
	            } 
	            else if (ip.isLoopbackAddress()) {
	                System.out.println("Type: Loopback Address");
	            } 
	            else if (ip.isLinkLocalAddress()) {
	                System.out.println("Type: Link Local Address");
	            } 
	            else if (ip.isSiteLocalAddress()) {
	                System.out.println("Type: Site Local (Private) Address");
	            } 
	            else if (ip.isMulticastAddress()) {
	                System.out.println("Type: Multicast Address");
	            } 
	            else {
	                System.out.println("Type: Public / Unicast (But Reserved Range)");
	            }

	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
}
