package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {

    public static int parseInt(String text, String fieldName) {


        try {
            int integer = Integer.parseInt(text.trim());
            return integer;

        } catch (NumberFormatException e) {

            throw new InvalidInputException(fieldName + " " + "must be a valid number");

        }

    }
}
