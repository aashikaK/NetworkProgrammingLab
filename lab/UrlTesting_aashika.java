package lab;

import java.net.URL;
import java.net.HttpURLConnection;

public class UrlTesting_aashika {
public static void main(String[] args) {
	try {
		URL url= new URL("https://www.pinterest.com");
		HttpURLConnection con=(HttpURLConnection) url.openConnection();
		con.setConnectTimeout(2000);
		con.connect();
		int code=con.getResponseCode();
		if(code==200) {
			System.out.println("URL is reachable within 2 seconds");
		}
		else {
            System.out.println("URL is not reachable. Response code: " + code);
        }
	}catch(Exception e) {
		System.out.println(e.getMessage());
	}
}
}
