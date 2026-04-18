package com.LowLevelDesign.questions.tinderSystemDesign.locationService;

import com.LowLevelDesign.questions.tinderSystemDesign.User;
import com.LowLevelDesign.questions.tinderSystemDesign.models.Location;

import java.util.List;

public interface LocationStrategy {
    List<User> findNearbyUsers(Location location, double maxDistance, List<User> allUsers);
}
