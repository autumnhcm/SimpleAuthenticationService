package vn.hcmut.student.AuthenticationService.manager;

import java.util.ArrayList;
import java.util.List;

import vn.hcmut.student.AuthenticationService.provider.AuthenticationProvider;
import vn.hcmut.student.AuthenticationService.provider.MemoryAuthenticationProvider;
import vn.hcmut.student.AuthenticationService.token.Authentication;


public class AuthenticationProviderManager implements AuthenticationManager {

    private final List<AuthenticationProvider> providers;

    public AuthenticationProviderManager() {
        this.providers = new ArrayList<>();
        this.providers.add(new MemoryAuthenticationProvider());
    }


    @Override
    public Authentication authenticate(Authentication auth) {
        for (AuthenticationProvider provider : providers) {
            if (provider.supports(auth.getClass())) {
                return provider.authenticate(auth);
            }
        }

        throw new IllegalArgumentException("none provider found!");
    }

}