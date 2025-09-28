package com.project.spring_boot.exceptions;

public class ResourceAlreadyExist extends RuntimeException {
    public ResourceAlreadyExist(String message){
        super(message);
    }
}
