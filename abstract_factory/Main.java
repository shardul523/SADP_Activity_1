package abstract_factory;

public class Main {
    public static void main(String[] args) {
        EvaluatorFactory gateFactory = FactoryProvider.getFactory("GATE");
        EvaluatorFactory jeeFactory = FactoryProvider.getFactory("JEE");

        System.out.println("----------- Abstract Factory Method ----------------");
        System.out.println("----------------  Exam : JEE  ----------------------");
        System.out.println(jeeFactory.createEssayEvaluator().evaluate("Essay answer"));
        System.out.println(jeeFactory.createFillinEvaluator().evaluate("Fill in the Blanks answer0"));
        System.out.println(jeeFactory.createMCQEvaluator().evaluate("MCQ Answer"));
        System.out.println(jeeFactory.createTrueFalseEvaluator().evaluate("True / False answer"));
        System.out.println();
        System.out.println("----------------  Exam : GATE  ---------------------");
        System.out.println(gateFactory.createEssayEvaluator().evaluate("Essay answer"));
        System.out.println(gateFactory.createFillinEvaluator().evaluate("Fill in the Blanks answer0"));
        System.out.println(gateFactory.createMCQEvaluator().evaluate("MCQ Answer"));
        System.out.println(gateFactory.createTrueFalseEvaluator().evaluate("True / False answer"));
    }
}
