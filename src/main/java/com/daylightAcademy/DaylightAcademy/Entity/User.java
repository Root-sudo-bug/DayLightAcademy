package com.daylightAcademy.DaylightAcademy.Entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
    public  class User extends Base{

    private String name;
    private String email;
    private String password;
    private String phoneNumber;

    public User(String name, String email, String password, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;

    }
     public void user() {

     }

    public User() {

    }
}
