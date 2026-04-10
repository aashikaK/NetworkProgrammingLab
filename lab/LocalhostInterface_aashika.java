package lab;

import java.net.*;

public class LocalhostInterface_aashika {
    public static void main(String[] args) {
        try {
            InetAddress local = InetAddress.getByName("localhost");
            NetworkInterface ni = NetworkInterface.getByInetAddress(local);

            System.out.println("Interface: " + ni.getName());
            System.out.println("Display Name: " + ni.getDisplayName());
        } 
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
