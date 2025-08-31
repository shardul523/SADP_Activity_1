package factory_method.JEE.evaluator;

public class JEE_truefalse_eval extends JEEEvaluator{
    @Override
    public String evaluate(String response) {
        return String.format("Evaluated %s as per %s True False question", response, JEEEvaluator.examName);
    }
}
