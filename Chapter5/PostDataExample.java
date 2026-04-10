package Chapter5;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class PostDataExample {
public static void main(String[] args) {
	try {
		URL url = new URL("https://example.com");
		HttpURLConnection con= (HttpURLConnection) url.openConnection();
		con.setRequestMethod("POST");
		con.setDoOutput(true);
		
		String data="name= "+URLEncoder.encode("Swastik","UTF-8")+ "&Program="+URLEncoder.encode("BCA","UTF-8");
		try(OutputStream os= con.getOutputStream()){
			os.write(data.getBytes(StandardCharsets.UTF_8));
			os.flush();
		}
		try(BufferedReader reader= new BufferedReader(
				new InputStreamReader(con.getInputStream()))){
			String line;
			while((line= reader.readLine())!=null) {
				System.out.println(line);
			}
		}
		con.disconnect();
	}
	catch (Exception e) {
		e.printStackTrace();
	}
}
}
