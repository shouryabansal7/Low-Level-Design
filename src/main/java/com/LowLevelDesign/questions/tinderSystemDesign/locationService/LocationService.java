package com.LowLevelDesign.questions.tinderSystemDesign.locationService;

import com.LowLevelDesign.questions.tinderSystemDesign.models.Location;
import com.LowLevelDesign.questions.tinderSystemDesign.User;

import java.util.List;

public class LocationService {
    private LocationStrategy strategy;

    // Singleton Pattern
    private static LocationService instance;

    private LocationService() {
        strategy = new BasicLocationStrategy();
    }

    public static LocationService getInstance() {
        if (instance == null) {
            instance = new LocationService();
        }
        return instance;
    }

    public void setStrategy(LocationStrategy newStrategy) {
        strategy = newStrategy;
    }

    public List<User> findNearbyUsers(Location location, double maxDistance, List<User> allUsers) {
        return strategy.findNearbyUsers(location, maxDistance, allUsers);
    }
}
