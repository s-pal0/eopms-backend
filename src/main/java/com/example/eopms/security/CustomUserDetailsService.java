package com.example.eopms.security;

import com.example.eopms.constant.MessageConstants;
import com.example.eopms.domain.entity.User;
import com.example.eopms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        String sanetizedEmail = email.trim();
        User user = userRepository.findByEmail(sanetizedEmail)
                .orElseThrow(()-> new UsernameNotFoundException(MessageConstants.USER_NOT_FOUND));

        return new CustomUserDetails(user);
    }
}
