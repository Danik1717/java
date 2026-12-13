package org.example;

class InvalidNumberFileException extends Exception {
    InvalidNumberFileException(long line, String message) {
        super("Line " + line + ": " + message);
    }
}
