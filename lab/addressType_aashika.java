package lab;

import java.net.InetAddress;
import java.net.URL;

public class addressType_aashika {
    public static void main(String[] args) {
        try {
            InetAddress address = InetAddress.getByName("www.google.com");
            System.out.println("Hostname: " + address.getHostName());
            System.out.println("Hostaddress: " + address.getHostAddress());

            URL url = new URL("https://www.google.com");
            System.out.println("Port: " + url.getPort());      
            System.out.println("Protocol: " + url.getProtocol());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
