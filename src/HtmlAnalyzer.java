import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Stack;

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

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );

            Stack<String> stack = new Stack<>();

            int currentDepth = 0;
            int maxDepth = 0;

            String anwser = null;
            boolean malformed = false;

            String line;

            while((line = br.readLine()) != null){

                line = line.trim();

                if(line.isEmpty()){
                    continue;
                }

                if(line.startsWith("<") && !line.startsWith("</")){

                    String tagName = line.substring(1, line.length()-1);

                    stack.push(tagName);
                    currentDepth++;

                } else if(line.startsWith("</")){

                    if(stack.isEmpty()){
                        malformed = true;
                        break;
                    }

                    String tagName = line.substring(2, line.length()-1);
                    String lastTagName = stack.pop();

                    if(!lastTagName.equals(tagName)){
                        malformed = true;
                        break;
                    }

                    currentDepth--;
                } else {

                    if(currentDepth > maxDepth){
                        maxDepth = currentDepth;
                        anwser = line;
                    }

                }
            }

            if(!stack.isEmpty() || currentDepth != 0){
                malformed = true;
            }

            if(malformed){
                System.out.println("malformed HTML");
            } else if(anwser != null){
                System.out.println(anwser);
            }

            br.close();
        } catch(Exception e){
            System.out.println("URL connection error");
        }
    }
}
