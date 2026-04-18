package com.LowLevelDesign.questions.proxyPattern.remoteProxy;

public class DataServiceProxy implements DataService {
    private RealDataService realService;

    public DataServiceProxy() {
        realService = new RealDataService();
    }

    @Override
    public String fetchData() {
        System.out.println("[DataServiceProxy] Connecting to remote service...");
        return realService.fetchData();
    }
}