package com.ohgiraffers.section22.interpreter.example;

public class Application1 {

    public static void main(String[] args) {

        String[] tokens = "1 + 2 * 3".split(" ");
        int total = 0;
        int term = Integer.parseInt(tokens[0]);
        for (int i = 1; i < tokens.length; i = i + 2) {
            if (tokens[i].equals("*")) {
                term = term * Integer.parseInt(tokens[i + 1]);
            } else {
                total = total + term;
                term = Integer.parseInt(tokens[i + 1]);
            }
        }
        System.out.println("1 + 2 * 3 = " + (total + term));
    }
}