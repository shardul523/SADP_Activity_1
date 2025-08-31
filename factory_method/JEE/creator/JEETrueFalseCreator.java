package factory_method.JEE.creator;

import factory_method.JEE.evaluator.JEEEvaluator;
import factory_method.JEE.evaluator.JEE_truefalse_eval;

public class JEETrueFalseCreator implements JEECreator{
    @Override
    public JEEEvaluator createEvaluator() {
        return new JEE_truefalse_eval();
    }
}
