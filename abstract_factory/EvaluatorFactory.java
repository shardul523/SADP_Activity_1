package abstract_factory;

public interface EvaluatorFactory {
    Evaluator createMCQEvaluator();
    Evaluator createEssayEvaluator();
    Evaluator createFillinEvaluator();
    Evaluator createTrueFalseEvaluator();
}