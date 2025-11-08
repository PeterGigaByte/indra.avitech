package com.avitech.app.database.model;

import java.util.Objects;

public record User(long userId, String userGuid, String userName) {
    public User(long userId, String userGuid, String userName) {
        this.userId = userId;
        this.userGuid = Objects.requireNonNull(userGuid);
        this.userName = Objects.requireNonNull(userName);
    }


    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userGuid='" + userGuid + '\'' +
                ", userName='" + userName + '\'' +
                '}';
    }
}
