package factory_method.GATE.evaluator;

public class GATE_mcq_eval extends GATEEvaluator{
    @Override
    public String evaluate(String response) {
        return String.format("Evaluated %s as per %s MCQ question", response, GATEEvaluator.examName);
    }
}
