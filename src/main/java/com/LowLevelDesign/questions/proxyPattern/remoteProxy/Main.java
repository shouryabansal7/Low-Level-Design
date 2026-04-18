package com.LowLevelDesign.questions.proxyPattern.remoteProxy;

public class Main {
    public static void main(String[] args) {
        DataService dataService = new DataServiceProxy();
        dataService.fetchData();
    }
}
