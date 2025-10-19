package com.daylightAcademy.DaylightAcademy.Services.ServiceImplementation;

import com.daylightAcademy.DaylightAcademy.Dto.UserDto;

public interface UserService {
    UserDto CreateUser(UserDto userDto);
    void updateUser(UserDto userDto);
    void deleteUser(int id);
}
