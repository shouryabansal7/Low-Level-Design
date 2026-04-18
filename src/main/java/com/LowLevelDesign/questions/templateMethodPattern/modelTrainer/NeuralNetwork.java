package com.LowLevelDesign.questions.templateMethodPattern.modelTrainer;

public class NeuralNetwork extends ModelTrainer{

    @Override
    void trainModel() {
        System.out.println("[NeuralNet] Training Neural Network for 100 epochs");
    }

    @Override
    void evaluateModel() {
        System.out.println("[NeuralNet] Evaluating accuracy and loss on validation set");
    }

    @Override
    void saveModel(){
        System.out.println("[NeuralNet] Serializing network weight to .h5 file");
    }

}
