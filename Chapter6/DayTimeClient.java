package Chapter6;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class DayTimeClient {
public static void main(String[] args) {
	try {
		Socket socket= new Socket("time.nist.gov",13); //hostname and port number are the parameters
		InputStream in= socket.getInputStream();
		BufferedReader reader= new BufferedReader(new InputStreamReader(in,"ASCII"));
		StringBuilder time= new StringBuilder();
		String line;
		while((line=reader.readLine())!=null) {
			time.append(line).append("\n");
		}
		System.out.println(time.toString());
		reader.close();
		socket.close();
	}
	catch (Exception e) {
		e.printStackTrace();
	}
}
}
