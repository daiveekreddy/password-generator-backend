package com.example.passwordgenerator.service;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class PasswordService {

    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+<>?";

    private static final SecureRandom random = new SecureRandom();

    public String generatePassword(int length) {

        if (length < 4) {
            length = 4;
        }

        List<Character> passwordChars = new ArrayList<>();

        passwordChars.add(getRandomChar(UPPERCASE));
        passwordChars.add(getRandomChar(NUMBERS));
        passwordChars.add(getRandomChar(SYMBOLS));
        passwordChars.add(getRandomChar(LOWERCASE));

        String allChars = LOWERCASE + UPPERCASE + NUMBERS + SYMBOLS;

        while (passwordChars.size() < length) {
            passwordChars.add(getRandomChar(allChars));
        }

        Collections.shuffle(passwordChars, random);

        StringBuilder password = new StringBuilder();
        for (char c : passwordChars) {
            password.append(c);
        }

        return password.toString();
    }

    private char getRandomChar(String chars) {
        return chars.charAt(random.nextInt(chars.length()));
    }
}
