package factory_method.JEE.creator;

import factory_method.JEE.evaluator.JEEEvaluator;
import factory_method.JEE.evaluator.JEE_essay_eval;

public class JEEEssayCreator implements JEECreator{
    @Override
    public JEEEvaluator createEvaluator() {
        return new JEE_essay_eval();
    }
}
