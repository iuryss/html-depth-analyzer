import java.io.BufferedReader;


public class HtmlAnalyzer {

    public static void main(String[] args) {

        if(args.length!=1){
            System.out.println("URL connection error");
            return;
        }

        try {
            BufferedReader br = HtmlReader.fromUrl(args[0]);

            HtmlDepthAnalyzer analyzer = new HtmlDepthAnalyzer();
            AnalysisResult analysis = analyzer.analyze(br);

            analysis.showResult();

            br.close();

        } catch (Exception e) {
            System.out.println("URL connection error");
        }
    }
}
