package com.example;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleFunctions {

    public String hello(String name){
        return "hello" + name + "!";
    }    

    public String today(){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-mm");
        return sdf.format(new Date());
    }

    public boolean isEven(int Number){
        return Number % 2== 0;
    }

    public String capitalize(String input){
        if(input==null){
            return input;
        }
        return input.substring(0,1).toUpperCase() + input.substring(1);
    }
}

