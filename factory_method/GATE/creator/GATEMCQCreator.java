package factory_method.GATE.creator;

import factory_method.GATE.evaluator.GATEEvaluator;
import factory_method.GATE.evaluator.GATE_mcq_eval;

public class GATEMCQCreator implements GATECreator{
    @Override
    public GATEEvaluator creaGateEvaluator() {
        return new GATE_mcq_eval();
    }
}
