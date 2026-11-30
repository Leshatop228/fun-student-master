package com.example.student.student.mapper;

import com.example.student.student.dto.user.UserRequest;
import com.example.student.student.dto.user.UserResponse;
import com.example.student.student.dto.user.UserResponseList;
import com.example.student.student.model.User;

import java.util.List;

public interface UserMapper {
    UserResponse toResponse(User user);
    User toEntity(UserRequest userRequest);
    List<UserResponse> toResponseList(List<User> users);
    UserResponseList toListResponse(List<User> users);

}
