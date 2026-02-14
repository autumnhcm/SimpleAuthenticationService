/*
    * Represent authenticated request or authenticated principal.
*/
package vn.hcmut.student.AuthenticationService.token;

import java.util.Collection;
import java.util.Collections;

import vn.hcmut.student.AuthenticationService.authority.GrantedAuthority;


public abstract class AbstractAuthenticationToken implements Authentication {

    private final Collection<? extends GrantedAuthority> authorities;
    private boolean authenticated;

    
    /**
     * default constructor
     */
    public AbstractAuthenticationToken() {
        this.authorities = Collections.emptyList();
        this.authenticated = false;
    } 



    /**
     * @param authorities
     * @param authenticated
     */
    public AbstractAuthenticationToken (Collection<? extends GrantedAuthority> authorities) {
        this.authorities =  authorities == null ?
                            Collections.emptyList() :
                            Collections.unmodifiableCollection(authorities);
        this.authenticated = false;
    }


    /**
     * @return authorities of token
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }


    /** 
     * @return authenticated of token
     */
    @Override
    public boolean isAuthenticated() {
        return this.authenticated;
    }
    

    /**
     * Can only set to false
     */ 
    public void setAuthenticated(boolean authenticated) {
        this.authenticated = authenticated;
    }

    
    /**
     * erase @code credentials for security
     */
    @Override
    public void eraseCredentials() {
        if (this.getPrincipal() instanceof CredentialsContainer container) {
            container.eraseCredentials();
        } 
    }
}