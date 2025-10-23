import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
public class OpenHtmlFile {
   public static void main(String[] args) {
       try {
           URL url = OpenHtmlFile.class.getResource("/test.html");
           if (url != null) {
               File htmlFile = new File(url.toURI());
               if (htmlFile.exists()) {
                   Desktop.getDesktop().browse(htmlFile.toURI());
               } else {
                   System.out.println("HTML file does not exist: " + url);
               }
           } else {
               System.out.println("URL is null");
           }
       } catch (Exception e) {
           e.printStackTrace();
       }
   }
}
