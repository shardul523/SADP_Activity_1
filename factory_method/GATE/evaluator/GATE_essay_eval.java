package factory_method.GATE.evaluator;

public class GATE_essay_eval extends GATEEvaluator{
    @Override
    public String evaluate(String response) {
        return String.format("Evaluated %s as per %s Essay question", response, GATEEvaluator.examName);
    }
}
