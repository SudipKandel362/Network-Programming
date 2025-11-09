import java.net.InetAddress;
import java.net.UnknownHostException;

public class equalmethodFB {
    public static void main(String[] args) {
        try {
            // Resolve both domains
            InetAddress fb = InetAddress.getByName("fb.com");
            InetAddress facebook = InetAddress.getByName("facebook.com");

            // Print resolved addresses
            System.out.println("fb.com resolved to: " + fb.getHostAddress());
            System.out.println("facebook.com resolved to: " + facebook.getHostAddress());

            // Compare equality
            System.out.println();
            System.out.println("Are fb.com and facebook.com equal?");
            System.out.println("Answer: " + fb.equals(facebook));

        } catch (UnknownHostException e) {
            System.out.println("Error resolving host: " + e.getMessage());
        }
    }
}

