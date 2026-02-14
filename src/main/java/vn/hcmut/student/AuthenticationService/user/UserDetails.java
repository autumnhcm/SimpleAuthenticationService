package vn.hcmut.student.AuthenticationService.user;

import java.util.Collection;

import vn.hcmut.student.AuthenticationService.authority.GrantedAuthority;

public interface UserDetails {
    Collection<? extends GrantedAuthority> getAuthorities();
    String getPassword();
    String getUsername();
    boolean isAccountNonExpired();
    boolean isAccountNonLocked();
    boolean isCredentialsNonExpired();
    boolean isEnabled();
}