package com.hoanglinh.spring_boot_template.exceptions;

import org.springframework.http.HttpStatus;

public class DictionaryWordNotFoundException extends ApplicationException {

    public DictionaryWordNotFoundException(String word) {
        super(String.format("Word '%s' not found in Dictionary API", word), HttpStatus.NOT_FOUND);
    }
}
