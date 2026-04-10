package lab;

import java.net.URI;

public class ResolveURI_aashika {
    public static void main(String[] args) {
        try {
            URI base = new URI("http://example.com");
            URI relative = new URI("colleges/SWASTIK#admission");

            URI resolved = base.resolve(relative);

            System.out.println("Base URI: " + base);
            System.out.println("Relative Path: " + relative);
            System.out.println("Resolved URI: " + resolved);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
