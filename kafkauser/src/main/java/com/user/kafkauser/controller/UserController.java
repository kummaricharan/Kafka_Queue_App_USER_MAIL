package com.user.kafkauser.controller;

import com.user.kafkauser.dto.UserResponseDto;
import com.user.kafkauser.entity.User;
import com.user.kafkauser.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping("/save")
    public ResponseEntity<User> save(@RequestBody User user){
        User savedUser = userService.save(user);

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setFrom("abc@gmail.com");
        userResponseDto.setTo(user.getMail());
        userResponseDto.setSubject("User info has been added to table");
        userResponseDto.setBody("User details added for "+user.getName());

        try{kafkaTemplate.send("sendMail",objectMapper.writeValueAsString(userResponseDto));}
        catch (Exception e){}

        return ResponseEntity.ok(user);

    }
}
