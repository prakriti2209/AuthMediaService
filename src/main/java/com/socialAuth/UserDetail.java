package com.socialAuth;

import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserDetail implements UserDetailsService {

    private AuthRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        MyUser user=this.repo.findByUserName(username).orElseThrow(()-> new UsernameNotFoundException(username));

        return User.builder()
                .username(user.getUserName())
                .password(user.getPassword())
                .roles(user.getUserRole())
                .build();
    }
}


