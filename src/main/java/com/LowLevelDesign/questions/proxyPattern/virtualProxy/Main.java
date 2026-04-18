package com.LowLevelDesign.questions.proxyPattern.virtualProxy;

public class Main {
    public static void main(String[] args){
        Image image1 = new ImageProxy("sample.jpg");
        image1.display();
    }
}