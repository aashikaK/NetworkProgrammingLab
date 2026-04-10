package multithread_lab;
import java.net.*;
import java.io.*;

public class DayTimeClient_aashika {
	public static void main(String[] args) {
		String serverAddress = "localhost"; int port = 13;
		try (Socket socket = new Socket(serverAddress, port)) {
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		String serverResponse = in.readLine(); 
		System.out.println("Server Date and Time: " + serverResponse);
		} catch (IOException ex) {
		System.err.println(ex);
		}
		}
}
