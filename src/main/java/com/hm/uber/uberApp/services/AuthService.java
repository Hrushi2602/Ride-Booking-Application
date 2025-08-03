package com.hm.uber.uberApp.services;

import com.hm.uber.uberApp.dto.DriverDto;
import com.hm.uber.uberApp.dto.SignUpDto;
import com.hm.uber.uberApp.dto.UserDto;

public interface AuthService {

    String[] login(String email, String password);

    UserDto signup(SignUpDto signUpDto);

    DriverDto onboardNewDriver(Long userId);
}
