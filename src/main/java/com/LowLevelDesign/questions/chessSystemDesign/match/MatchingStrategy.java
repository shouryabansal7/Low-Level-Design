package com.LowLevelDesign.questions.chessSystemDesign.match;

import com.LowLevelDesign.questions.chessSystemDesign.model.User;

import java.util.List;

public interface MatchingStrategy {
    User findMatch(User user, List<User> waitingUsers);
}
