package com.end.commonlibrary.exception;

public class DuplicateResourceException extends ApplicationException {
    public DuplicateResourceException(String resource, String field, Object value) {
        super(resource + " already exists for field " + field + " : " + value);
    }
}
