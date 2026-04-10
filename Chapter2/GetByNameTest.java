package Chapter2;

import java.net.InetAddress; 
public class GetByNameTest {
	public static void main(String[] args){
		try{
		InetAddress address=InetAddress.getByName("www.facebook.com");
		 System.out.println(address);
		 System.out.println("Host Address: "+ address.getHostAddress());
		 System.out.println("Host Name: "+ address.getHostName());
		 System.out.println("Cannonical Host Name: "+ address.getCanonicalHostName());
		}catch(Exception e)
		{
			System.out.println(e);
		}
		}
}
