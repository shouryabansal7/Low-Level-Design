package com.LowLevelDesign.questions.templateMethodPattern.modelTrainer;

public abstract class ModelTrainer {
    public final void templateMethod(String dataPath){
        loadData(dataPath);
        preprocessData();
        trainModel();
        evaluateModel();
        saveModel();
    }

    void loadData(String dataPath){
        System.out.println("[Common] loading dataset from "+ dataPath);
    }

    void preprocessData(){
        System.out.println("[Common] Splitting into train/test and normalising");
    }

    abstract void trainModel();
    abstract void evaluateModel();

    void saveModel(){
        System.out.println("[Common] Saving model to disk as default format");
    }

}
