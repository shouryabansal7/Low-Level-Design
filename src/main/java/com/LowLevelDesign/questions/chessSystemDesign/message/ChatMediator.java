package com.LowLevelDesign.questions.chessSystemDesign.message;

import com.LowLevelDesign.questions.chessSystemDesign.model.User;

public interface ChatMediator {
    void sendMessage(Message message, User user);
    void addUser(User user);
    void removeUser(User user);
}
