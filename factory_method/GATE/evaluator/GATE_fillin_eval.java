package factory_method.GATE.evaluator;

public class GATE_fillin_eval extends GATEEvaluator{ 
    @Override
    public String evaluate(String response) {
        return String.format("Evaluated %s as per %s Fill in the Blanks question", response, GATEEvaluator.examName);
    }
}
