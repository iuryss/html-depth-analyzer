public class AnalysisResult {

    private final boolean malformed;
    private final String deepestText;

    public AnalysisResult(boolean malformed, String deepestText) {
        this.malformed = malformed;
        this.deepestText = deepestText;
    }

    public boolean isMalformed() {
        return malformed;
    }

    public String getDeepestText() {
        return deepestText;
    }

    public void showResult(){

        if (this.malformed) {
            System.out.println("malformed HTML");
        } else if (this.deepestText != null) {
            System.out.println(deepestText);
        }

    }
}
