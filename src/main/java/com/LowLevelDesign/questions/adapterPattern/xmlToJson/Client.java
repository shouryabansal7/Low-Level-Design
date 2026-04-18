package com.LowLevelDesign.questions.adapterPattern.xmlToJson;

public class Client {

    public void getReport(Report report, String rawData){
        System.out.println("Processed JSON: "
                + report.getJsonData(rawData));
    }
}
