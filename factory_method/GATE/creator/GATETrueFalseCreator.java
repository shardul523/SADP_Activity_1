package factory_method.GATE.creator;

import factory_method.GATE.evaluator.GATEEvaluator;
import factory_method.GATE.evaluator.GATE_truefalse_eval;

public class GATETrueFalseCreator implements GATECreator{
    @Override
    public GATEEvaluator creaGateEvaluator() {
        return new GATE_truefalse_eval();
    }
}
