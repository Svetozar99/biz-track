package com.biz_track.biz_track.service.impl;

import com.biz_track.biz_track.dto.request.LoginDTO;
import com.biz_track.biz_track.dto.request.RegisterDTO;
import com.biz_track.biz_track.dto.response.JwtDTO;
import com.biz_track.biz_track.exception.InvalidRequestException;
import com.biz_track.biz_track.model.User;
import com.biz_track.biz_track.model.UserAuth;
import com.biz_track.biz_track.repository.UserRepository;
import com.biz_track.biz_track.security.JwtUtils;
import com.biz_track.biz_track.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    @Autowired
    UserRepository userRepository;

//    @Autowired
//    UlogaRepository roleRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    private static final String BEARER_TYPE = "Bearer";

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtils jwtUtils;
    @Override
    public void register(RegisterDTO request) throws InvalidRequestException {
        Integer usernameExists = userRepository.existsByUsername(request.getUsername());
        if (usernameExists > 0) throw new InvalidRequestException("username already exists");

        Integer emailExists = userRepository.existsByEmail(request.getEmail());
        if (emailExists > 0) throw new InvalidRequestException("email already exists");

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole("2"); //NUMBER 2 IS USER, NUMBER 1 IS ADMIN

        user.setCreatedAt(LocalDateTime.now());

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
//        user.setIsActive(true);
        userRepository.save(user);

    }

    @Override
    public JwtDTO login(LoginDTO request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserAuth userDetails = (UserAuth) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(item -> item.getAuthority())
                .collect(Collectors.toList());

        return JwtDTO.builder()
                .token(jwt)
                .type(BEARER_TYPE)
                .username(userDetails.getUsername())
                .email(userDetails.getEmail())
                .name(userDetails.getName())
                .roles(roles)
                .build();
    }
}
