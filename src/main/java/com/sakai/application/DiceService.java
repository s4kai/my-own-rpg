package com.sakai.application;

import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class DiceService {
    public static int rollD20(){
        int randomNumber = ThreadLocalRandom.current().nextInt(0, 21);

        System.out.println("Número aleatório: " + randomNumber);

        return randomNumber;
    }
}
