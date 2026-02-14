package vn.hcmut.student.AuthenticationService.token;

import java.util.Collection;

import vn.hcmut.student.AuthenticationService.authority.GrantedAuthority;

public interface Authentication {
    Object getPrincipal();
    Object getCredentials();
    Collection<? extends GrantedAuthority> getAuthorities();
    boolean isAuthenticated();
    void eraseCredentials();
}