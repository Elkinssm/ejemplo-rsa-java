package com.ejemplo.rsa;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

public class RSADemo {

    public static void main(String[] args) throws Exception {
        // Generar par de claves
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        KeyPair pair = keyGen.generateKeyPair();
        PublicKey publicKey = pair.getPublic();
        PrivateKey privateKey = pair.getPrivate();

        System.out.println("Clave pública: " + Base64.getEncoder().encodeToString(publicKey.getEncoded()));
        System.out.println("Clave privada: " + Base64.getEncoder().encodeToString(privateKey.getEncoded()));

        // Mensaje de ejemplo
        String mensaje = "Hola, este es un mensaje secreto";

        // Cifrado
        byte[] mensajeCifrado = EncryptRSA.encrypt(mensaje, publicKey);
        System.out.println("Mensaje cifrado: " + Base64.getEncoder().encodeToString(mensajeCifrado));

        // Descifrado
        String mensajeDescifrado = DecryptRSA.decrypt(mensajeCifrado, privateKey);
        System.out.println("Mensaje descifrado: " + mensajeDescifrado);
    }
}
