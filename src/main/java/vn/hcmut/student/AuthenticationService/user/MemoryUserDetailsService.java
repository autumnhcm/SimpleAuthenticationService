package vn.hcmut.student.AuthenticationService.user;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import vn.hcmut.student.AuthenticationService.authority.Role;
import vn.hcmut.student.AuthenticationService.encoder.BCryptPasswordEncoder;
import vn.hcmut.student.AuthenticationService.encoder.PasswordEncoder;


public class MemoryUserDetailsService implements UserDetailsService {
    
    private final Map<String, UserDetails> users = new HashMap<>();
    /**
    * constructor 
    * simulate data
    */
   public MemoryUserDetailsService() {
        PasswordEncoder encoder = new BCryptPasswordEncoder();

        users.put (
            "john", 
            new User("John",
                encoder.encode("0001"),
                List.of(new Role("ROLE_USER"))
            )
        );
        users.put (
            "anna", 
            new User("Anna",
                encoder.encode("0002"),
                List.of(new Role("ROLE_USER"))
            )
        );
        users.put (
            "autumn", 
            new User("Autumn",
                encoder.encode("0003"),
                List.of(new Role("ROLE_USER"))
            )
        );
        users.put (
            "kenny", 
            new User("Kenny",
                encoder.encode("0004"),
                List.of(new Role("ROLE_ADMIN"))
            )
        );
        users.put (
            "charlie", 
            new User("Charlie",
                encoder.encode("0005"),
                List.of(new Role("ROLE_USER"))
            )
        );
   }

    @Override
    public UserDetails loadUserByUsername (String username) {
        if (username == null){
            throw new IllegalArgumentException("username cannot be null");
        }

        UserDetails user = users.get(username);
        
        if (user == null) {
            throw new IllegalArgumentException("user not found: " + username);
        }

        return user;
    }
}