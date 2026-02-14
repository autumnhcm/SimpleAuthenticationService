package vn.hcmut.student.AuthenticationService.manager;

import vn.hcmut.student.AuthenticationService.token.Authentication;

public interface AuthenticationManager {
    Authentication authenticate (Authentication auth);
}