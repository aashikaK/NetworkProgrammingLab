package lab;
import java.net.*;
import java.util.*;

public class CookieStore_aashika {
	public static void main(String[] args) {
		try {
		CookieManager manager = new CookieManager();
		CookieHandler.setDefault(manager);
		URL url = new URL("https://www.google.com");
		URLConnection connection = url.openConnection();
		connection.getContent(); 
		CookieStore store = manager.getCookieStore();
		List<HttpCookie> cookies = store.getCookies();
		System.out.println("Cookies Retrieved:");
		for (HttpCookie cookie : cookies) {
		System.out.println("Name : " + cookie.getName());
		System.out.println("Value : " + cookie.getValue());
		System.out.println("Domain: " + cookie.getDomain());
//		System.out.println("----------------------");
		}
		} catch (Exception e) {
		System.out.println(e);}}

}
