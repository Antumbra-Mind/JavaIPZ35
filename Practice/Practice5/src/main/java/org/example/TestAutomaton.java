package org.example;

public class TestAutomaton {

    public static String run(String input) {
        String state = "S";

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (state.equals("S")) {
                if (c == 'T') {
                    state = "1";
                } else {
                    state = "S";
                }
            } else if (state.equals("1")) {
                if (c == 'E') {
                    state = "2";
                } else if (c == 'T') {
                    state = "1";
                } else {
                    state = "S";
                }
            } else if (state.equals("2")) {
                if (c == 'S') {
                    state = "3";
                } else if (c == 'T') {
                    state = "1";
                } else {
                    state = "S";
                }
            } else if (state.equals("3")) {
                if (c == 'T') {
                    state = "F";
                } else {
                    state = "S";
                }
            }
        }

        return state;
    }
}