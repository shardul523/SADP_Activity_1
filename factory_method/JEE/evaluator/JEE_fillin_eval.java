package factory_method.JEE.evaluator;

public class JEE_fillin_eval extends JEEEvaluator {
    @Override
    public String evaluate(String response) {
        return String.format("Evaluated %s as per %s Fill in the Blanks question", response, JEEEvaluator.examName);
    }
}
