package com.JFSoftwere.LMS.Util.Security;


import org.mindrot.jbcrypt.BCrypt;

public class PasswordManager {
    public String PasswordEncryption(String password) {
       return BCrypt.hashpw(password, BCrypt.gensalt(10));

    }
    public boolean checkPassword(String password, String encryptedPassword) {
        return BCrypt.checkpw(password, encryptedPassword);
    }

}
