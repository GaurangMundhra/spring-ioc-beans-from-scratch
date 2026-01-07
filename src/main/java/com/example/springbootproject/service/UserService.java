package com.example.springbootproject.service;

import com.example.springbootproject.bean.UserConfig;

public class UserService {

    UserConfig userConfig;

    public UserService(UserConfig userConfig)
    {
        this.userConfig = userConfig;
    }
}
