package com.biz_track.biz_track.service.impl;

import com.biz_track.biz_track.model.User;
import com.biz_track.biz_track.repository.UserRepository;
import com.biz_track.biz_track.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repository;
    @Override
    public User findByUsername(String username) throws UsernameNotFoundException {
        return repository.findByUsernameOrEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found with username: " + username));
    }
}
