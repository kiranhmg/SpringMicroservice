package com.example.quize.exceptions;



    public class QuestionNotFoundException extends RuntimeException {

        public QuestionNotFoundException(String message) {
            super(message);
        }
    }


