package com.coding.dto;

import lombok.Data;

@Data
public class UserDto {

    private Long userId;

    private String name;

    private String email;

    private String pwd;

    private String pwdUpdated;

    private Long phno;

    private Long countryId;

    private Long stateId;

    private Long cityId;



}
