package com.LowLevelDesign.questions.adapterPattern.xmlToJson;

public interface Report {

    // now takes the raw data string and returns JSON
    String getJsonData(String Data);
}
