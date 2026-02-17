package com.spirng.security.model;

import lombok.Data;

@Data
public class CustomerRequest {
    private Integer id;
    private String username;
    private String email;
    private String password;
}
