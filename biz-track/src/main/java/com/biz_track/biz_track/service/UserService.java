package com.biz_track.biz_track.service;

import com.biz_track.biz_track.model.User;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface UserService {
    User findByUsername(String username) throws UsernameNotFoundException;
}
