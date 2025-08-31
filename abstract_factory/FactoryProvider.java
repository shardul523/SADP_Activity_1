package abstract_factory;

import abstract_factory.GATE.GATEFactory;
import abstract_factory.JEE.JEEFactory;

public class FactoryProvider {
    static EvaluatorFactory getFactory(String examName) {
        if (examName.toUpperCase().equals("GATE")) 
            return new GATEFactory();
        else if (examName.toUpperCase().equals("JEE"))
            return new JEEFactory();
        return null;
    }
}
