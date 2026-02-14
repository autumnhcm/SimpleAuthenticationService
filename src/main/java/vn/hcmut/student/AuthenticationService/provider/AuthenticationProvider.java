package vn.hcmut.student.AuthenticationService.provider;

import vn.hcmut.student.AuthenticationService.token.Authentication;

public interface AuthenticationProvider {
    Authentication authenticate(Authentication auth);
    boolean supports(Class<?> auth);
}