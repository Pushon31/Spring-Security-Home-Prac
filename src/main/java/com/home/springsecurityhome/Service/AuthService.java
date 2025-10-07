package com.home.springsecurityhome.Service;

import com.home.springsecurityhome.Dto.LoginRequestDto;
import com.home.springsecurityhome.Dto.LoginResponseDto;
import com.home.springsecurityhome.Dto.SignupResponseDto;
import com.home.springsecurityhome.Entity.User;
import com.home.springsecurityhome.Repository.UserRepository;
import com.home.springsecurityhome.Security.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );
        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateToken(user);

        return new LoginResponseDto(token, user.getId());

    }

    public SignupResponseDto signUp(LoginRequestDto signUpRequestDto) {

        User user = userRepository.findByUsername(signUpRequestDto.getUsername()).orElse(null);

        if (user != null) throw new IllegalArgumentException("User already exists");

        user = userRepository.save(User.builder()
                .username(signUpRequestDto.getUsername())
                .password(passwordEncoder.encode(signUpRequestDto.getPassword()))
                .build());
        return new SignupResponseDto(user.getId(), user.getUsername());

    }
}
