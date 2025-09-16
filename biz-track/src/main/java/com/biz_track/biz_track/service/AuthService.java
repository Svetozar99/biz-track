package com.biz_track.biz_track.service;

import com.biz_track.biz_track.dto.request.LoginDTO;
import com.biz_track.biz_track.dto.request.RegisterDTO;
import com.biz_track.biz_track.dto.response.JwtDTO;
import com.biz_track.biz_track.dto.response.MeDTO;
import com.biz_track.biz_track.exception.InvalidRequestException;

import java.security.Principal;

public interface AuthService {
    void register(RegisterDTO request) throws InvalidRequestException;
    JwtDTO login(LoginDTO request);

    MeDTO getMe(Principal principal);
}
