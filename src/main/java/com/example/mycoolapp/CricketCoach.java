package com.example.mycoolapp;

import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach {

    @Override
    public String getExcercise(){
        return "Workout for 15 minutes.";
    }
}
