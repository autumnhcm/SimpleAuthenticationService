package vn.hcmut.student.AuthenticationService.encoder;

import at.favre.lib.crypto.bcrypt.BCrypt;


public class BCryptPasswordEncoder implements PasswordEncoder {

    private final int strength;

    public BCryptPasswordEncoder () {
        this(10);
    }

    public BCryptPasswordEncoder (int strength) {
        this.strength = strength;
    }


    @Override
    public String encode(CharSequence rawPassword) {
        if (rawPassword == null || rawPassword.length() == 0) {
            throw new IllegalArgumentException("password cannot be empty!");
        }
        return BCrypt.withDefaults().hashToString(this.strength, rawPassword.toString().toCharArray());
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encoderString) {
        if (rawPassword == null || rawPassword.length() == 0 || encoderString == null || encoderString.length() == 0) {
            return false;
        }
        return BCrypt.verifyer().verify(rawPassword.toString().toCharArray(), encoderString).verified;
    }
}