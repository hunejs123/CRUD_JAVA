package com.project.JavaBackend.customexceptions;
//BÁO LỖI NGƯỜI DÙNG KHÔNG CÓ QUYỀN
public class PermissionDenyException extends Exception{
    public PermissionDenyException(String message) {
        super(message);
    }
}
