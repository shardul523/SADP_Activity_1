package factory_method.GATE.creator;

import factory_method.GATE.evaluator.GATEEvaluator;
import factory_method.GATE.evaluator.GATE_essay_eval;

public class GATEEssayCreator implements GATECreator{
    @Override
    public GATEEvaluator creaGateEvaluator() {
        return new GATE_essay_eval();
    }
}
