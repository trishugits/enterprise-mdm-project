package com.end.commonlibrary.exception;

public class ResourceNotFoundException extends ApplicationException {
    public ResourceNotFoundException(String resource, Object id) {
        super(resource + " not found for this id: " + id);
    }
}
