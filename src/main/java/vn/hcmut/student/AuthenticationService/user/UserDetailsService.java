package vn.hcmut.student.AuthenticationService.user;

public interface UserDetailsService {
    UserDetails loadUserByUsername(String username);
}
