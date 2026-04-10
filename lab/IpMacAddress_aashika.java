package lab;

import java.net.*;

public class IpMacAddress_aashika {
    public static void main(String[] args) throws Exception {

        // Enter the real host IP here (not localhost)
        InetAddress ip = InetAddress.getByName("192.168.1.1");   // example: router
        System.out.println("IP: " + ip.getHostAddress());

        NetworkInterface ni = NetworkInterface.getByInetAddress(ip);

        if (ni == null) {
            System.out.println("Network Interface not found for this IP.");
            return;
        }

        byte[] mac = ni.getHardwareAddress();

        if (mac == null) {
            System.out.println("MAC: Not available (host not on your local network)");
            return;
        }

        System.out.print("MAC: ");
        for (int i = 0; i < mac.length; i++) {
            System.out.printf("%02X%s", mac[i], (i < mac.length - 1) ? "-" : "");
        }
    }
}
