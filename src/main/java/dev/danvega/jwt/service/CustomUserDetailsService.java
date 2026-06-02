package dev.danvega.jwt.service;

import dev.danvega.jwt.model.MyFakeUser;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {


    private final Map<String, MyFakeUser> fakeDatabase = new HashMap<>();

    public CustomUserDetailsService() {

        fakeDatabase.put("dvega", new MyFakeUser(
                99L,
                "dvega",
                "{noop}password",
                "dvega@example.com",
                List.of("read", "write", "ROLE_USER", "SCOPE_read")
        ));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        MyFakeUser fakeUser = fakeDatabase.get(username);


        List<SimpleGrantedAuthority> grantedAuthorities = fakeUser.getAuthorities().stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());


        return new org.springframework.security.core.userdetails.User(
                fakeUser.getUsername(),
                fakeUser.getPassword(),
                grantedAuthorities
        );
    }

    public MyFakeUser getFakeUserByUsername(String username) {
        return fakeDatabase.get(username);
    }
}
