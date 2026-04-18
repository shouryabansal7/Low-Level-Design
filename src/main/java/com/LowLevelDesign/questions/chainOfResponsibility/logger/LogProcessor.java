package com.LowLevelDesign.questions.chainOfResponsibility.logger;

public abstract class LogProcessor {

    public static int ERROR = 1;
    public static int INFO = 2;
    public static int DEBUG = 3;

    LogProcessor nextLoggerProcessor;

    public LogProcessor(LogProcessor logProcessor){
        this.nextLoggerProcessor=logProcessor;
    }

    public void log(int logLevel, String message){
        if(nextLoggerProcessor != null){
            nextLoggerProcessor.log(logLevel, message);
        }
    }
}
