package abstract_factory.JEE;

import abstract_factory.Evaluator;
import abstract_factory.EvaluatorFactory;

public class JEEFactory implements EvaluatorFactory {
    @Override
    public Evaluator createEssayEvaluator() {
        return new JEE_essay_eval();
    }

    @Override
    public Evaluator createFillinEvaluator() {
        return new JEE_fillin_eval();
    }

    @Override
    public Evaluator createMCQEvaluator() {
        return new JEE_mcq_eval();
    }

    @Override
    public Evaluator createTrueFalseEvaluator() {
        return new JEE_truefalse_eval();
    }
}
