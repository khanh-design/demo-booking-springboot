package org.example.demobooking.service;

import org.example.demobooking.model.UserPrincipal;
import org.example.demobooking.model.Users;
import org.example.demobooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users users = userRepository.findByUsername(username);
        if (users == null) {
            System.out.println("User not found...");
            throw new UsernameNotFoundException("User not found...");
        }
        return UserPrincipal.build(users);
    }
}
