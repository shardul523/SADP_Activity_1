package factory_method.JEE.evaluator;

public class JEE_mcq_eval extends JEEEvaluator {
    @Override
    public String evaluate(String response) {
        return String.format("Evaluated %s as per %s MCQ question", response, JEEEvaluator.examName);
    }
}
