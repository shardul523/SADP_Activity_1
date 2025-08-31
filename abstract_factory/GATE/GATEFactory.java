package abstract_factory.GATE;

import abstract_factory.Evaluator;
import abstract_factory.EvaluatorFactory;

public class GATEFactory implements EvaluatorFactory {
    @Override
    public Evaluator createEssayEvaluator() {
        return new GATE_essay_eval();
    }

    @Override
    public Evaluator createFillinEvaluator() {
        return new GATE_fillin_eval();
    }

    @Override
    public Evaluator createMCQEvaluator() {
        return new GATE_mcq_eval();
    }

    @Override
    public Evaluator createTrueFalseEvaluator() {
        return new GATE_truefalse_eval();
    }
}
