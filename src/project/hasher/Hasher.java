package project.hasher;

import java.util.Base64;

public class Hasher {
    public static String hasher (String password){
        String hash = Base64.getEncoder().encodeToString(password.getBytes());
        return hash;
    }
}
