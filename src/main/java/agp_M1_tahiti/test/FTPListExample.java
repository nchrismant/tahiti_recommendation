package agp_M1_tahiti.test;
import org.apache.commons.net.ftp.FTPClient;
import java.io.IOException;

public class FTPListExample {

    public static void main(String[] args) {
        FTPClient ftpClient = new FTPClient();

        try {
            ftpClient.connect("files.000webhost.com");
            ftpClient.login("achrefghezil", "AGP123456*");

            String[] files = ftpClient.listNames("/public_html/description");
            for (String file : files) {
                System.out.println(file);
            }

            ftpClient.logout();
            ftpClient.disconnect();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
