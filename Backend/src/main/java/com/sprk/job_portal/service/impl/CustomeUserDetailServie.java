package com.sprk.job_portal.service.impl;

import com.sprk.job_portal.config.CustomeUserDetails;
import com.sprk.job_portal.constant.UserConstant;
import com.sprk.job_portal.dto.UserDto;
import com.sprk.job_portal.entity.User;
import com.sprk.job_portal.exception.UserNotFoundException;
import com.sprk.job_portal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomeUserDetailServie implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String cridentails) throws UsernameNotFoundException {
        User user=userRepository.findByFullName(cridentails)
                .or(()->userRepository.findByEmail(cridentails))
                .orElseThrow(()->new UsernameNotFoundException("User Not found"));
        UserDetails userDetails=new CustomeUserDetails(user);
        return userDetails;
    }
}
