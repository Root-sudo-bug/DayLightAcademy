package com.daylightAcademy.DaylightAcademy.Services.ServiceImplementation;

import com.daylightAcademy.DaylightAcademy.Dto.ApiResponse;
import com.daylightAcademy.DaylightAcademy.Dto.UserDto;
import com.daylightAcademy.DaylightAcademy.Entity.User;
import com.daylightAcademy.DaylightAcademy.Mapper.UserMapper;
import com.daylightAcademy.DaylightAcademy.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import static jdk.internal.org.jline.utils.InfoCmp.Capability.user1;

@Service
@AllArgsConstructor

public class UserServiceImpl  implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = new User();
        user.setId(user.getId());
        user.setName(userDto.getName());
        user.setPassword(userDto.getPassword());
        user.setEmail(userDto.getEmail());
        user.setPhoneNumber(userDto.getPhoneNumber());

        User user1 = userRepository.save(user);

        return userMapper.mapToDto(user1);


    }

    @Override
    public ApiResponse updateUser(UserDto userDto) {
        User user = new User();
        ApiResponse apiResponse = new ApiResponse();
        if (userRepository.findById(userDto.getId()).isEmpty()) {
            apiResponse.setMessage("User not found");
            apiResponse.setStatus("404");
            return apiResponse;
        }

        user.setId(userDto.getID());
        user.setName(userDto.getName());
        user.setPassword(userDto.getPassword());
        user.setEmail(userDto.getEmail());
        user.setPhoneNumber(userDto.getphoneNumber());
        userRepository.save(user);

        apiResponse.setMessage("User updated");
        apiResponse.setStatus("200");
        return apiResponse;


    }

    @Override
    public ApiResponse deleteUser(Long id) {
        ApiResponse apiResponse = new ApiResponse();

        if (userRepository.fidnById(id).isEmpty()) {
            apiResponse.setMessage("User not found");
            apiResponse.setStatus("404");
            return apiResponse;
        }

        userRepository.deleteById(id);

        apiResponse.setMessage("User deleted");
        apiResponse.setStatus("200");
        return apiResponse;
    }
}
