package com.user.kafkauser.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity(name="USER_DATA")
@Getter
@Setter
public class User extends BaseModel{

    private String name;
    private String mail;
    private String password;
}
