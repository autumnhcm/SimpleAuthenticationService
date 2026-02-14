package vn.hcmut.student.AuthenticationService.provider;

import vn.hcmut.student.AuthenticationService.encoder.BCryptPasswordEncoder;
import vn.hcmut.student.AuthenticationService.encoder.PasswordEncoder;
import vn.hcmut.student.AuthenticationService.token.Authentication;
import vn.hcmut.student.AuthenticationService.token.UsernamePasswordAuthenticationToken;
import vn.hcmut.student.AuthenticationService.user.MemoryUserDetailsService;
import vn.hcmut.student.AuthenticationService.user.UserDetails;
import vn.hcmut.student.AuthenticationService.user.UserDetailsService;


public class MemoryAuthenticationProvider implements AuthenticationProvider {
    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;

    public MemoryAuthenticationProvider () {
        this(new MemoryUserDetailsService(), new BCryptPasswordEncoder());
    }

    public MemoryAuthenticationProvider (UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        this.userDetailsService = userDetailsService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Authentication authenticate(Authentication auth) {
        UserDetails user = userDetailsService.loadUserByUsername(auth.getPrincipal().toString().toLowerCase());
        boolean isMatches = passwordEncoder.matches(auth.getCredentials().toString(), user.getPassword());

        if (!isMatches) {           
            throw new IllegalArgumentException("Wrong password!");
        }

        return new UsernamePasswordAuthenticationToken(
            user, 
            null, 
            user.getAuthorities()
        );

    }
    
    @Override
    public boolean supports(Class<?> auth) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(auth);
    }
}