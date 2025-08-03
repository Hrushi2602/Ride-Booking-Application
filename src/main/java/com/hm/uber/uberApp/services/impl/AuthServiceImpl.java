package com.hm.uber.uberApp.services.impl;

import com.hm.uber.uberApp.dto.DriverDto;
import com.hm.uber.uberApp.dto.SignUpDto;
import com.hm.uber.uberApp.dto.UserDto;
import com.hm.uber.uberApp.entities.User;
import com.hm.uber.uberApp.entities.enums.Role;
import com.hm.uber.uberApp.repositories.UserRepository;
import com.hm.uber.uberApp.security.JWTService;
import com.hm.uber.uberApp.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public String[] login(String email, String password) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );

        } catch (BadCredentialsException ex) {
            return new String[] {String.valueOf(new RuntimeException("Invalid username or password"))};
        } catch (DisabledException ex) {
            throw new RuntimeException("User is disabled");
        } catch (LockedException ex) {
            throw new RuntimeException("User account is locked");
        } catch (AuthenticationException ex) {
            throw new RuntimeException("Authentication failed" + ex.getMessage());
        }

        User user = (User) authentication.getPrincipal();
        String accessToken = jwtService.generateToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        return new String[]{accessToken, refreshToken};
    }

    @Override
    public UserDto signup(SignUpDto signUpDto) {

       Optional<Object> user = userRepository.findByEmail(signUpDto.getEmail());
       if (user.isPresent()){
          throw  new RuntimeException("cannot signup,user already present with this email" + signUpDto.getEmail());
       }
       User mappedUser = modelMapper.map(signUpDto, User.class);
       mappedUser.setPassword(passwordEncoder.encode(mappedUser.getPassword()));
       mappedUser.setRoles(Set.of(Role.RIDER));

       User savedUser  = userRepository.save(mappedUser);

        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public DriverDto onboardNewDriver(Long userId) {
        return null;
    }
}
