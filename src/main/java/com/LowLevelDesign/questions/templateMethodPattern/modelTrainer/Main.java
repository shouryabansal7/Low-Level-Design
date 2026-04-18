package com.LowLevelDesign.questions.templateMethodPattern.modelTrainer;

public class Main {
    public static void main(String[] args) {
        System.out.println("Neural Network");
        ModelTrainer modelTrainer = new NeuralNetwork();
        modelTrainer.templateMethod("date/images/");

        System.out.println("Decision Tree");
        modelTrainer = new DecisionTree();
        modelTrainer.templateMethod("date/images/");
    }
}
