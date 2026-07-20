package com.example.userapi.shared;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class Utils {

    private final Random rand = new Random();

    private final  String ALPHABETS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    public String generateUserId(int length){
        return generateRandomUserId(length);
    }

    private String generateRandomUserId(int length){
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(ALPHABETS.charAt(rand.nextInt(ALPHABETS.length())));
        }
        return new String(sb);
    }

}
