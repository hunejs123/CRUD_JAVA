package com.project.JavaBackend.services;

import com.project.JavaBackend.DTO.UserDTO;
import com.project.JavaBackend.customexceptions.DataNotFoundException;
import com.project.JavaBackend.models.User;

public interface IUserService {
    User createUser(UserDTO userDTO) throws Exception;
    String login(String phoneNumber, String password) throws Exception;
}

