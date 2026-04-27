package org.huellas.service;

import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    public String encriptarPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    public boolean verificarPassword(String password, String hash) {
        return BCrypt.checkpw(password, hash);
    }
}