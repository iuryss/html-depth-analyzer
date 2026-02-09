import Exceptions.UrlConnectionException;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class HtmlReader {

    public static BufferedReader fromUrl(String urlString) throws UrlConnectionException {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            return new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );
        } catch (Exception e) {
            throw new UrlConnectionException("URL connection error");
        }
    }
}
