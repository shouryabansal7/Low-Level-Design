package com.LowLevelDesign.questions.tinderSystemDesign.matcher;

import com.LowLevelDesign.questions.tinderSystemDesign.User;

public interface Matcher {
    double calculateMatchScore(User user1, User user2);
}
