# Ejemplo práctico de RSA en Java con Maven

## Introducción
Este proyecto muestra una implementación del algoritmo RSA en Java 17, organizada con Maven y basada exclusivamente en las bibliotecas estándar de Java (`java.security` y `javax.crypto`). El objetivo es ofrecer una guía práctica para comprender el cifrado asimétrico mediante la generación de claves, el cifrado y el descifrado de mensajes.

RSA continúa siendo uno de los algoritmos más utilizados en la práctica, presente en certificados digitales, conexiones HTTPS y firmas electrónicas.

---

## Estructura del proyecto
```
ejemplo-rsa-java/
├── pom.xml
└── src/main/java/com/ejemplo/rsa/
    ├── KeyGeneratorRSA.java   # Genera el par de claves pública y privada
    ├── EncryptRSA.java        # Cifra mensajes con la clave pública
    ├── DecryptRSA.java        # Descifra mensajes con la clave privada
    └── RSADemo.java           # Demostración integral del flujo RSA
```

---

## Requisitos
- Java 17 (compatible desde Java 11).
- Apache Maven 3.8 o superior.
- Un IDE opcional: IntelliJ IDEA, Eclipse o NetBeans.

---

## Compilación y ejecución
Desde la carpeta raíz del proyecto:

1. Compilar (recomendado antes de cada ejecución):
   ```bash
   mvn clean compile
   ```
2. Ejecutar la demostración con la clase principal definida en el `exec-maven-plugin`:
   ```bash
   mvn exec:java
   ```

---

## Ejemplo de salida
```text
Mensaje cifrado (Base64): XJ0kH9vGfO+3Qf5i6aZ4...
Mensaje descifrado: Hola, este es un mensaje secreto
```

---

## Descripción técnica
- `KeyGeneratorRSA` genera un par de claves RSA de 2048 bits.
- `EncryptRSA` cifra un mensaje de texto empleando la clave pública.
- `DecryptRSA` descifra el mensaje cifrado con la clave privada.
- `RSADemo` integra las clases anteriores en un flujo de prueba.

Este flujo ilustra el funcionamiento básico de RSA: el remitente cifra el mensaje con la clave pública del receptor, y el receptor lo descifra con su clave privada.

---

## Referencias
- Diffie, W., & Hellman, M. (1976). *New directions in cryptography*. IEEE Transactions on Information Theory, 22(6), 644-654.
- Rivest, R., Shamir, A., & Adleman, L. (1978). *A method for obtaining digital signatures and public-key cryptosystems*. Communications of the ACM, 21(2), 120-126.
- Stallings, W. (2017). *Cryptography and Network Security: Principles and Practice* (7ª ed.). Pearson.
- Schneier, B. (2015). *Applied Cryptography: Protocols, Algorithms, and Source Code in C*. Wiley.
