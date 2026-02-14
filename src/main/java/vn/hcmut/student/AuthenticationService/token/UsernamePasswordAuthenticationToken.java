package vn.hcmut.student.AuthenticationService.token;

import java.util.Collection;

import vn.hcmut.student.AuthenticationService.authority.GrantedAuthority;


public class UsernamePasswordAuthenticationToken extends AbstractAuthenticationToken {

    private final Object principal;
    private Object credentials;


    /**
     * before authenticated
     */
    public UsernamePasswordAuthenticationToken (Object principal, Object credentials) {
        super();
        this.principal = principal;
        this.credentials = credentials;
    }


    /**
     * after authenticated
     */
    public UsernamePasswordAuthenticationToken (Object principal, Object credentials, Collection<? extends GrantedAuthority> authorities) {
        super (authorities);
        this.principal = principal;
        this.credentials = credentials;
        super.setAuthenticated(true);
    }

    @Override 
    public void setAuthenticated(boolean authenticated) {
        if (authenticated) {
            throw new IllegalArgumentException("cannot set this token to trusted!");
        }
        super.setAuthenticated(false);
    }

    @Override
    public Object getPrincipal() {
        return this.principal;
    }

    @Override
    public Object getCredentials() {
        return this.credentials;
    }

    @Override
    public void eraseCredentials() {
        super.eraseCredentials();
        this.credentials = null;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return super.getAuthorities();
    }
    
}