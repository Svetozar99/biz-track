package com.biz_track.biz_track.service.impl;

import com.biz_track.biz_track.dto.request.LoginDTO;
import com.biz_track.biz_track.dto.request.RegisterDTO;
import com.biz_track.biz_track.dto.response.JwtDTO;
import com.biz_track.biz_track.dto.response.MeDTO;
import com.biz_track.biz_track.exception.InvalidRequestException;
import com.biz_track.biz_track.model.User;
import com.biz_track.biz_track.model.UserAuth;
import com.biz_track.biz_track.repository.UserRepository;
import com.biz_track.biz_track.security.JwtUtils;
import com.biz_track.biz_track.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    private static final String BEARER_TYPE = "Bearer";

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager,
                           JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
    }

    @Override
    public void register(RegisterDTO request) throws InvalidRequestException {
        if (userRepository.existsByUsername(request.getUsername()) > 0)
            throw new InvalidRequestException("username already exists");

        if (userRepository.existsByEmail(request.getEmail()) > 0)
            throw new InvalidRequestException("email already exists");

        var user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("2"); // 2 = USER, 1 = ADMIN
        user.setCreatedAt(LocalDateTime.now());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());

        userRepository.save(user);
    }

    @Override
    public JwtDTO login(LoginDTO request) {
        var authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        var jwt = jwtUtils.generateJwtToken(authentication);

        var userDetails = (UserAuth) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(a -> a.getAuthority())
                .toList();

        return JwtDTO.builder()
                .token(jwt)
                .type(BEARER_TYPE)
                .username(userDetails.getUsername())
                .email(userDetails.getEmail())
                .name(userDetails.getName())
                .roles(roles)
                .build();
    }

    @Override
    public MeDTO getMe(Principal principal) {
        if (principal == null || principal.getName().isEmpty()) {
            return new MeDTO(null, null, null, null);
        }

        return userRepository.findByUsernameOrEmail(principal.getName())
                .map(u -> {
                    var me = new MeDTO();
                    me.setId(u.getId());
                    me.setEmail(u.getEmail());
                    me.setUsername(u.getUsername());
                    me.setRole(u.getRole());
                    return me;
                })
                .orElse(new MeDTO(null, null, null, null));
    }
}
