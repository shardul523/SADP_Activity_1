package factory_method.JEE.creator;

import factory_method.JEE.evaluator.JEEEvaluator;
import factory_method.JEE.evaluator.JEE_mcq_eval;

public class JEEMCQCreator implements JEECreator {
    @Override
    public JEEEvaluator createEvaluator() {
        return new JEE_mcq_eval();
    }
}
