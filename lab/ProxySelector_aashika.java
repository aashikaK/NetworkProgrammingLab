package lab;
import java.net.*;
import java.util.List;
import java.io.*;

public class ProxySelector_aashika {
	public static void main(String[] args) {
		try {
		ProxySelector.setDefault(new ProxySelector() {
		@Override
		public List<Proxy> select(URI uri) {
		System.out.println("Selecting proxy for URI: " + uri);
		return List.of(Proxy.NO_PROXY);
		}
		@Override
		public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
		System.out.println("Connection failed to " + uri + " via " + sa);
		}
		});
		URI uri = new URI("http://www.facebook.com");
		ProxySelector selector = ProxySelector.getDefault();
		List<Proxy> proxies = selector.select(uri);
		System.out.println("Proxies returned for " + uri + ":");
		for (Proxy proxy : proxies) {
		System.out.println(proxy);
		}
		} catch (Exception e) {
		e.printStackTrace();
		}
		}

}
