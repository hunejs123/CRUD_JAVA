package com.project.JavaBackend.customexceptions;
//BÁO LỖI DỮ LIỆU KHÔNG HỢP LỆ
public class InvalidParamException extends Exception{
    public InvalidParamException(String message) {
        super(message);
    }
}
