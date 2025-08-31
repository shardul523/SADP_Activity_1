package factory_method.JEE.creator;

import factory_method.JEE.evaluator.JEEEvaluator;

public interface JEECreator {
    JEEEvaluator createEvaluator();
}
