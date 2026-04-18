package com.LowLevelDesign.questions.flyweightPattern.asteroid;

import java.util.HashMap;
import java.util.Map;

// Flyweight Factory
class AsteroidFactory {
    private static Map<String, AsteroidFlyWeight> flyweights = new HashMap<>();

    public static AsteroidFlyWeight getAsteroid(int length, int width, int weight,
                                                String color, String texture, String material) {

        String key = length + "_" + width + "_" + weight + "_" + color + "_" + texture + "_" + material;

        if (!flyweights.containsKey(key)) {
            flyweights.put(key, new AsteroidFlyWeight(length, width, weight, color, texture, material));
        }

        return flyweights.get(key);
    }

    public static int getFlyweightCount() {
        return flyweights.size();
    }

    public static long getTotalFlyweightMemory() {
        return flyweights.size() * AsteroidFlyWeight.getMemoryUsage();
    }

    public static void cleanup() {
        flyweights.clear();
    }
}