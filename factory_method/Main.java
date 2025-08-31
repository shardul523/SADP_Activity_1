package factory_method;

import factory_method.GATE.creator.GATEEssayCreator;
import factory_method.GATE.creator.GATEFillinCreator;
import factory_method.GATE.creator.GATEMCQCreator;
import factory_method.GATE.creator.GATETrueFalseCreator;
import factory_method.JEE.creator.JEEEssayCreator;
import factory_method.JEE.creator.JEEFillinCreator;
import factory_method.JEE.creator.JEEMCQCreator;
import factory_method.JEE.creator.JEETrueFalseCreator;

public class Main {
    public static void main(String[] args) {
        System.out.println("----------- Factory Method ----------------");
        System.out.println("---------     Exam : JEE  -------------------");
        System.out.println(new JEEEssayCreator().createEvaluator().evaluate("Essay answer"));
        System.out.println(new JEEFillinCreator().createEvaluator().evaluate("Fill in the Blanks answer0"));
        System.out.println(new JEEMCQCreator().createEvaluator().evaluate("MCQ Answer"));
        System.out.println(new JEETrueFalseCreator().createEvaluator().evaluate("True / False answer"));
        System.out.println();
        System.out.println("----------------  Exam : GATE  ---------------------");
        System.out.println(new GATEEssayCreator().creaGateEvaluator().evaluate("Essay answer"));
        System.out.println(new GATEFillinCreator().creaGateEvaluator().evaluate("Fill in the Blanks answer0"));
        System.out.println(new GATEMCQCreator().creaGateEvaluator().evaluate("MCQ Answer"));
        System.out.println(new GATETrueFalseCreator().creaGateEvaluator().evaluate("True / False answer"));
    }
}

