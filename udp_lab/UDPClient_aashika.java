package udp_lab;
import java.net.*;
import java.util.Scanner;

public class UDPClient_aashika {
	public static void main(String args[]) throws Exception {
		byte[] sendData = new byte[1024];
byte[] receiveData = new byte[1024];
System.out.println("Say Something: ");
Scanner sc = new Scanner(System.in);
String inFromUser = sc.nextLine();
DatagramSocket clientSocket = new DatagramSocket(0);
InetAddress IPAddress = InetAddress.getByName("localhost");

sendData = inFromUser.getBytes();
DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, IPAddress, 9876);
clientSocket.send(sendPacket);
DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
clientSocket.receive(receivePacket);
String modifiedSentence = new String(receivePacket.getData());
System.out.println("FROM SERVER:" + modifiedSentence);
clientSocket.close();
}

}
