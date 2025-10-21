package com.daylightAcademy.DaylightAcademy.Controller;

import com.daylightAcademy.DaylightAcademy.Dto.ApiResponse;
import com.daylightAcademy.DaylightAcademy.Dto.UserDto;
import com.daylightAcademy.DaylightAcademy.Services.ServiceImplementation.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

    @RestController
    @RequestMapping("/api/v1")
    @RequiredArgsConstructor

    public class userController {

        private final UserService userService;

        @PostMapping("/create")
        public UserDto create(@RequestBody UserDto userDto) {
            return userService.createUser(userDto);
        }

        @PutMapping("/update")
        public ApiResponse updateUser(@RequestBody UserDto userDto) {
            return userService.updateUser(userDto);
        }

        @DeleteMapping("/delete")
        public ApiResponse deleteUser(@RequestBody Map<String, Long> payload) {
            Long id = payload.get("id");
            return userService.deleteUser(id);

        }

        @DeleteMapping("/delete/{id}")
        public ApiResponse deleteUser(@PathVariable Long id) {
            return userService.deleteUser(id);
        }
    }

