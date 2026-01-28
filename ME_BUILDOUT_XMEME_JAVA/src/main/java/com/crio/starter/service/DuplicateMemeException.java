package com.crio.starter.service;

public class DuplicateMemeException extends RuntimeException {
    public DuplicateMemeException(String message) {
        super(message);
    }
}
