package com.mail.kafkamail.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {

    private String from;
    private String to;
    private String Subject;
    private String Body;
}
