package com.project.JavaBackend.customexceptions;
//BÁO LỖI DỮ LIỆU KHÔNG TỒN TẠI
public class DataNotFoundException extends RuntimeException{
    public DataNotFoundException(String message) {
        super(message);
    }
}
