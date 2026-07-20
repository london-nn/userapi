package com.example.userapi.ui.controller;

import com.example.userapi.exceptions.UserServiceException;
import com.example.userapi.service.UserService;
import com.example.userapi.shared.dto.UserDTO;
import com.example.userapi.ui.model.request.UserDetailsRequestModel;
import com.example.userapi.ui.model.request.UserLoginRequestModel;
import com.example.userapi.ui.model.response.ErrorMessages;
import com.example.userapi.ui.model.response.OperationStatusModel;
import com.example.userapi.ui.model.response.RequestOperationStatus;
import com.example.userapi.ui.model.response.UserRest;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public UserRest getUser(@PathVariable String id) {
        UserRest returnValue = new UserRest();
        UserDTO userDTO = userService.getUserByUserId(id);
        BeanUtils.copyProperties(userDTO, returnValue);
        return returnValue;
    }

    @GetMapping("/getUserByEmail/{email}")
    public UserRest getUserByEmail(@PathVariable String email) {
        UserRest returnValue = new UserRest();
        UserDTO userDTO = userService.getUser(email);
        BeanUtils.copyProperties(userDTO, returnValue);
        return returnValue;
    }

    @PostMapping
    public UserRest createUser(@RequestBody UserDetailsRequestModel userDetails) {

        UserRest returnValue = new UserRest();

        if(userDetails.getFirstName().isEmpty() ||
        userDetails.getLastName().isEmpty() ||
        userDetails.getEmail().isEmpty() ||
        userDetails.getPassword().isEmpty()) {
            throw new UserServiceException(ErrorMessages.MISSING_REQUIRED_FIELD.getErrorMessage());
        }


        UserDTO userDTO = new UserDTO();
        BeanUtils.copyProperties(userDetails, userDTO);
        UserDTO createdUser = userService.createUser(userDTO);

        BeanUtils.copyProperties(createdUser, returnValue);
        return returnValue;
    }

    @PutMapping("/{id}")
    public UserRest updateUser(@PathVariable String id, @RequestBody UserDetailsRequestModel userDetails) {
        UserRest returnValue = new UserRest();
        UserDTO userDTO = new UserDTO();
        BeanUtils.copyProperties(userDetails, userDTO);
        UserDTO updatedUser = userService.updateUser(id, userDTO);
        BeanUtils.copyProperties(updatedUser, returnValue);
        return returnValue;
    }

    @DeleteMapping("/{id}")
    public OperationStatusModel deleteUser(@PathVariable String id) {
        OperationStatusModel operationStatusModel = new OperationStatusModel();
        operationStatusModel.setOperationName(RequestOperationName.DELETE.name());
        userService.deleteUser(id);
        operationStatusModel.setOperationResult(RequestOperationStatus.SUCCESS.name());
        return operationStatusModel;
    }

    @GetMapping()
    public List<UserRest> getUsers(@RequestParam(value = "page", defaultValue = "0") int page,
                                   @RequestParam(value = "limit", defaultValue = "25") int limit){
        List<UserRest> returnValueList = new ArrayList<>();
        List<UserDTO> userDTOS = userService.getAllUsers(page, limit);
        for(UserDTO userDTO : userDTOS) {
            UserRest userRest = new UserRest();
            BeanUtils.copyProperties(userDTO, userRest);
            returnValueList.add(userRest);
        }
        return returnValueList;
    }

    @PostMapping("/login")
    public UserRest login(@RequestBody UserLoginRequestModel userLogin) {
        UserRest returnValue = new UserRest();
        UserDTO userDTO = userService.login(userLogin.getEmail(), userLogin.getPassword());
        BeanUtils.copyProperties(userDTO, returnValue);
        return returnValue;
    }
}
