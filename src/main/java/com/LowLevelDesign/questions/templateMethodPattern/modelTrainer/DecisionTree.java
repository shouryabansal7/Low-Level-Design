package com.LowLevelDesign.questions.templateMethodPattern.modelTrainer;

public class DecisionTree extends ModelTrainer{

    @Override
    void trainModel() {
        System.out.println("[DecisionTree]: Building decision tree with max_depth=5");
    }

    @Override
    void evaluateModel() {
        System.out.println("[DecisionTree]: Computing classification report (precison/recall)");
    }
}
