package vn.hcmut.student.AuthenticationService.authority;


public class Role implements GrantedAuthority {
    private final String role;

    public Role(String role) {
        this.role = role;
    }
    
    @Override
    public String getAuthority() {
        return this.role;
    }  

}