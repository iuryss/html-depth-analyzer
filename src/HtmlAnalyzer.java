import java.net.HttpURLConnection;
import java.net.URL;

public class HtmlAnalyzer {

    public static void main(String[] args) {

        if(args.length!=1){
            System.out.println("URL connection error");
            return;
        }

        String urlString = args[0];

        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");


        } catch(Exception e){
            System.out.println("URL connection error");
        }
    }
}
