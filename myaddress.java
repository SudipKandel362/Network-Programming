import java.net.*;

public class myaddress {

    public static void main(String[] args) {
        // Example IP addresses to test
        String[] testIPs = {
            "192.168.1.1",
            "2001:0db8:85a3:0000:0000:8a2e:0370:7334",
            "localhost",
            "invalid_ip"
        };

        for (String ip : testIPs) {
            System.out.println(checkIPVersion(ip));
        }
         
    }

    public static String checkIPVersion(String ip) {
        try {
            InetAddress address = InetAddress.getByName(ip);

            if (address instanceof Inet4Address) {
                return ip + " → IPv4";
            } 
            else if (address instanceof Inet6Address) {
                return ip + " → IPv6";
            } 
            else {
                return ip + " → Unknown type";
            }
        } 
        catch (UnknownHostException e) {
            return ip + " → Invalid IP address";
        }
    }
}
