package com.biz_track.biz_track.controller;

import com.biz_track.biz_track.dto.request.LoginDTO;
import com.biz_track.biz_track.dto.request.RegisterDTO;
import com.biz_track.biz_track.dto.response.JwtDTO;
import com.biz_track.biz_track.dto.response.MeDTO;
import com.biz_track.biz_track.dto.response.ResponseDTO;
import com.biz_track.biz_track.exception.InvalidRequestException;
import com.biz_track.biz_track.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping(value = "api/auth")
public class AuthController {
    @Autowired
    AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ResponseDTO> register(@Valid @RequestBody RegisterDTO registerRequest) {

        try {
            authService.register(registerRequest);
            return ResponseEntity.ok(ResponseDTO.builder()
                    .message("Success")
                    .build());

        } catch (InvalidRequestException e) {
            return ResponseEntity.badRequest().body(ResponseDTO.builder()
                    .message(e.getMessage())
                    .build());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<JwtDTO> login(@Valid @RequestBody LoginDTO loginRequest) {
        JwtDTO response = authService.login(loginRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<MeDTO> me(Principal principal) {
        MeDTO response = authService.getMe(principal);
        return ResponseEntity.ok(response);
    }
}
