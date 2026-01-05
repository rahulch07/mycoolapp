package com.example.mycoolapp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.example.mycoolapp.Coach;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class ExcerciseRestController {

    private Coach myCoach;

    @Autowired
    public ExcerciseRestController(Coach theCoach){
        myCoach = theCoach;
    }

    @GetMapping("/excercise")
    public String getExcercise() {
        return myCoach.getExcercise();
    }
    
}
