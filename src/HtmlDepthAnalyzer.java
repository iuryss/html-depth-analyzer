import java.io.BufferedReader;
import java.util.Stack;

public class HtmlDepthAnalyzer {

    public AnalysisResult analyze(BufferedReader reader) throws Exception {

        Stack<String> stack = new Stack<>();

        int currentDepth = 0;
        int maxDepth = 0;

        String answer = null;
        boolean malformed = false;

        String line;

        while ((line = reader.readLine()) != null) {

            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            if(line.startsWith("<!--")) {
                continue;
            }

            if (line.startsWith("<") && !line.startsWith("</")) {

                String tagName = line.substring(1, line.length() - 1);
                stack.push(tagName);
                currentDepth++;

            } else if (line.startsWith("</")) {

                if (stack.isEmpty()) {
                    malformed = true;
                    break;
                }

                String tagName = line.substring(2, line.length() - 1);
                String lastTag = stack.pop();

                if (!lastTag.equals(tagName)) {
                    malformed = true;
                    break;
                }

                currentDepth--;

            } else {

                if (currentDepth > maxDepth) {
                    maxDepth = currentDepth;
                    answer = line;
                }
            }
        }

        if (!stack.isEmpty() || currentDepth != 0) {
            malformed = true;
        }

        return new AnalysisResult(malformed, answer);
    }
}
