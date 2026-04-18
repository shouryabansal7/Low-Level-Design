package com.LowLevelDesign.questions.tinderSystemDesign.matcher;

import com.LowLevelDesign.questions.tinderSystemDesign.enums.MatcherType;

public class MatcherFactory {
    public static Matcher createMatcher(MatcherType type) {
        switch (type) {
            case BASIC:
                return new BasicMatcher();
            case INTERESTS_BASED:
                return new InterestBasedMatcher();
            case LOCATION_BASED:
                return new LocationBasedMatcher();
            default:
                return new BasicMatcher();
        }
    }
}
