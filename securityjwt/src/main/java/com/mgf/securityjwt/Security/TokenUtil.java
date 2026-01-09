package com.mgf.securityjwt.Security;

import java.util.Base64;

public class TokenUtil {

    public static String generateToken(Long userId) {
        String data = userId + ":" + System.currentTimeMillis();
        return Base64.getEncoder().encodeToString(data.getBytes());
    }

    public static Long validateToken(String token) {
        try {
            String decoded = new String(Base64.getDecoder().decode(token));
            return Long.parseLong(decoded.split(":")[0]);
        } catch (Exception e) {
            return null;
        }
    }
}
