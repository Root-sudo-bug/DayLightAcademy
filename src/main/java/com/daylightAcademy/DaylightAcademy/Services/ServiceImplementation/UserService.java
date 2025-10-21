package com.daylightAcademy.DaylightAcademy.Services.ServiceImplementation;

import com.daylightAcademy.DaylightAcademy.Dto.ApiResponse;
import com.daylightAcademy.DaylightAcademy.Dto.UserDto;

public interface UserService {

    UserDto createUser(UserDto userDto);

    ApiResponse updateUser(UserDto userDto);

    ApiResponse deleteUser(Long id);
}
