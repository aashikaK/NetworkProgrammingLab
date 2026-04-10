package lab;

import java.net.InetAddress;

public class CheckIpVersion_aashika {
public static void main(String[] args) {
	try {
	 InetAddress address = InetAddress.getByName("192.168.1.1");
	 if(address.getAddress().length==4) {
		 System.out.println("This is an IPv4 address");
	 }
	 else if(address.getAddress().length==16) {
		 System.out.println("This is an IPv6 address");
	 }
}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
}
}
