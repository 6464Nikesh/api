package com.api.api.controllers;

import com.api.api.models.*;
import com.api.api.repository.StudentRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController()
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/getAllUser")
    public ResponseModel getUsers() {
        ResponseModel responseModel = null;

        List<UserDTO> userDTOS = new ArrayList<UserDTO>();

        List<User> users = new ArrayList<User>(studentRepository.findAll());

        for (User user : users) {

            UserDTO userDTO = new UserDTO(user.getId(), user.getUserName(), user.getUserType(), user.getEmailId(), user.getMobileNumber());

            userDTOS.add(userDTO);
        }

        responseModel = new ResponseModel(200, "All Users", userDTOS);

        return responseModel;
    }
}
