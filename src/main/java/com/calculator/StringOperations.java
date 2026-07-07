package com.calculator;

public class StringOperations {

    public String reverse(String text){

        return new StringBuilder(text)
                .reverse()
                .toString();

    }

}