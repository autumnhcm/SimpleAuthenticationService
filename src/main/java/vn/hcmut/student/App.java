package vn.hcmut.student;

import vn.hcmut.student.AuthenticationService.authority.GrantedAuthority;
import vn.hcmut.student.AuthenticationService.manager.AuthenticationManager;
import vn.hcmut.student.AuthenticationService.manager.AuthenticationProviderManager;
import vn.hcmut.student.AuthenticationService.token.Authentication;
import vn.hcmut.student.AuthenticationService.token.UsernamePasswordAuthenticationToken;
import vn.hcmut.student.AuthenticationService.user.UserDetails;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Authentication token = new UsernamePasswordAuthenticationToken ("John", "0001");
        AuthenticationManager manager = new AuthenticationProviderManager();
        Authentication result = manager.authenticate(token);
        printAuth(result);
    }

    private static void printAuth (Authentication auth) {
        System.out.println("#".repeat(10) + " Authentication " + "#".repeat(10));
        UserDetails user = (UserDetails)auth.getPrincipal();
        System.out.println("username: " +user.getUsername());
        System.out.println("password: " + user.getPassword());
        System.out.println("enabled: " + user.isEnabled());
        System.out.println("expired: " + !user.isAccountNonExpired());
        System.out.println("locked:" + !user.isAccountNonLocked());
        System.out.println("credentials expired: " + !user.isCredentialsNonExpired());
        System.out.println("#".repeat(30));

        System.out.println("credential after remove: " + auth.getCredentials());
        System.out.print("authorities: ");
        for (GrantedAuthority author: auth.getAuthorities()) {
            System.out.print(author.getAuthority());
        }
        System.out.println();
        System.out.println("authenticated: " + auth.isAuthenticated());
    }
}
