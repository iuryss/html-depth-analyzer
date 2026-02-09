import Exceptions.MalformedHtmlException;
import java.io.IOException;

import java.io.BufferedReader;
import java.util.Stack;

public class HtmlDepthAnalyzer {

    public String analyze(BufferedReader reader) throws IOException, MalformedHtmlException {

        Stack<String> stack = new Stack<>();

        int currentDepth = 0;
        int maxDepth = 0;

        String answer = null;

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
                    throw new MalformedHtmlException("malformed HTML");
                }

                String tagName = line.substring(2, line.length() - 1);
                String lastTag = stack.pop();

                if (!lastTag.equals(tagName)) {
                    throw new MalformedHtmlException("malformed HTML");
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
            throw new MalformedHtmlException("malformed HTML");
        }

        return answer;
    }
}
