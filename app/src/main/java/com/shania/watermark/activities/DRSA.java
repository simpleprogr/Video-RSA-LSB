package com.shania.watermark.activities;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Scanner;

public class DRSA {

    private BigInteger p, q, n, totient, e, d;

    public DRSA(BigInteger p, BigInteger q, BigInteger d) {
        this.p = p;
        this.q = q;
        n = p.multiply(q);
        totient = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        e = BigInteger.probablePrime((p.bitLength() + q.bitLength()) / 2, new SecureRandom());

        while (totient.gcd(e).compareTo(BigInteger.ONE) > 0 && e.compareTo(totient) < 0) {
            e = e.add(BigInteger.ONE);
        }

        this.d = d;

        //d = e.modInverse(totient);
    }

    public BigInteger getE() {
        return e;
    }

    public BigInteger getD() {
        return d;
    }

    public BigInteger getN() {
        return n;
    }

    public BigInteger encrypt(BigInteger message) {
        return message.modPow(e, n);
    }

    public BigInteger decrypt(BigInteger encrypted) {
        return encrypted.modPow(d, n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input nilai p dan q secara manual
        System.out.println("Masukkan nilai p:");
        BigInteger p = new BigInteger(scanner.nextLine());
        System.out.println("Masukkan nilai q:");
        BigInteger q = new BigInteger(scanner.nextLine());

        RSA rsa = new RSA(p, q);

        // Input teks yang akan dienkripsi
        System.out.println("Masukkan teks yang akan dienkripsi:");
        String text = scanner.nextLine();

        // Enkripsi setiap karakter
        StringBuilder encryptedText = new StringBuilder();
        for (char character : text.toCharArray()) {
            BigInteger charValue = BigInteger.valueOf((int) character);
            BigInteger encryptedCharValue = rsa.encrypt(charValue);
            encryptedText.append(encryptedCharValue.toString()).append(" ");
        }
        System.out.println("Teks terenkripsi dalam bentuk desimal: " + encryptedText.toString());

        // Dekripsi teks
        StringBuilder decryptedText = new StringBuilder();
        String[] encryptedValues = encryptedText.toString().split(" ");
        for (String value : encryptedValues) {
            BigInteger encryptedCharValue = new BigInteger(value);
            BigInteger decryptedCharValue = rsa.decrypt(encryptedCharValue);
            decryptedText.append((char) decryptedCharValue.intValue());
        }
        System.out.println("Teks asli setelah dekripsi: " + decryptedText.toString());
    }
}