package factory_method.GATE.creator;

import factory_method.GATE.evaluator.GATEEvaluator;
import factory_method.GATE.evaluator.GATE_fillin_eval;

public class GATEFillinCreator implements GATECreator{
    @Override
    public GATEEvaluator creaGateEvaluator() {
        return new GATE_fillin_eval();
    }
}
