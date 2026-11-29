package org.example;

import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class Logger {
    ArrayList<String> logs = new ArrayList<>();

    public Logger(){}

    public void log(String mes){
        textFormatting.info(mes);
        logs.add(mes);
    }

    public void warn(String mes){
        textFormatting.warning(mes);
        logs.add(mes);
    }

    public void alert(String mes){
        textFormatting.red(mes);
        logs.add(mes);
    }
}
