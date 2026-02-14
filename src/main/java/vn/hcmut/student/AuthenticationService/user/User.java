package vn.hcmut.student.AuthenticationService.user;

import java.util.Collection;

import vn.hcmut.student.AuthenticationService.authority.GrantedAuthority;
import vn.hcmut.student.AuthenticationService.token.CredentialsContainer;

public class User implements UserDetails, CredentialsContainer {
    private String password;
    private final Collection<? extends GrantedAuthority> authorities;
    private final String username;
    private final boolean enabled;
    private final boolean accountNonExpired;
    private final boolean credentialsNonExpired;
    private final boolean accountNonLocked;

    public User(String username, 
                String password,
                Collection<? extends GrantedAuthority> authorities ) {
                    this(username, password, true, true, true, true, authorities);
    }

    public User(String username, 
                String password, 
                boolean enabled, 
                boolean accountNonExpired, 
                boolean credentialsNonExpired, 
                boolean accountNonLocked,
                Collection<? extends GrantedAuthority> authorities ) {
                    this.authorities = authorities;
                    this.username = username;
                    this.password = password;
                    this.enabled = enabled;
                    this.accountNonExpired = accountNonExpired;
                    this.credentialsNonExpired = credentialsNonExpired;
                    this.accountNonLocked = accountNonLocked;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return this.accountNonExpired;
    }

    @Override
    public boolean isAccountNonLocked() {
        return this.accountNonLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return this.credentialsNonExpired;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public void eraseCredentials() {
        this.password = null;
    }
}