package com.hoanglinh.spring_boot_template.exceptions;

import org.springframework.http.HttpStatus;

public class DictionaryApiFetchException extends ApplicationException {

    public DictionaryApiFetchException(String message) {
        super(message, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public DictionaryApiFetchException(String message, HttpStatus status) {
        super(message, status);
    }
}
