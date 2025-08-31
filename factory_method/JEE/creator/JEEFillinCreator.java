package factory_method.JEE.creator;

import factory_method.JEE.evaluator.JEEEvaluator;
import factory_method.JEE.evaluator.JEE_fillin_eval;

public class JEEFillinCreator implements JEECreator {
    @Override
    public JEEEvaluator createEvaluator() {
        return new JEE_fillin_eval();
    }
}
