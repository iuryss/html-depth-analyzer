import Exceptions.MalformedHtmlException;
import Exceptions.UrlConnectionException;
import java.io.IOException;

import java.io.BufferedReader;


public class HtmlAnalyzer {

    public static void main(String[] args) throws Exception {

        if(args.length!=1){
            System.out.println("URL connection error");
            return;
        }

        try {
            BufferedReader br = HtmlReader.fromUrl(args[0]);

            HtmlDepthAnalyzer analyzer = new HtmlDepthAnalyzer();
            String result = analyzer.analyze(br);

            if(result != null){
                System.out.println(result);
            }

            br.close();

        } catch (MalformedHtmlException e) {
            System.out.println("malformed HTML");
        }  catch (UrlConnectionException | IOException e) {
            System.out.println("URL connection error");
        }
    }
}
