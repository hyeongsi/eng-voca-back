package com.example.demo.security.service;

import com.example.demo.common.dao.CommonDAO;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

    private final CommonDAO commonDAO;

    public CustomUserDetailService(CommonDAO commonDAO) {
        this.commonDAO = commonDAO;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {


        return null;
    }
}
