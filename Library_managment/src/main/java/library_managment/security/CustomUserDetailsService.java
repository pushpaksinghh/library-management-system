package library_managment.security;

import library_managment.entity.User;
import library_managment.repositry.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService  implements UserDetailsService {
private  final UserRepository userRepository;
@Override
public UserDetails loadUserByUsername(String email )throws UsernameNotFoundException{
    User user =userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("user Not Found"+email));
    return org.springframework.security.core.userdetails.User
            .withUsername(user.getEmail())
            .password(user.getPassword())
            .roles(user.getRole().name())
            .build();
}
}
