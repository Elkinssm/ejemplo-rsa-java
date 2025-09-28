package com.ejemplo.rsa;

import javax.crypto.Cipher;
import java.security.PrivateKey;

public class DecryptRSA {
    public static String decrypt(byte[] data, PrivateKey privateKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        return new String(cipher.doFinal(data));
    }
}
