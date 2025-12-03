package com.luis.print3d.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoogleUserRequest {
    private String googleId;
    private String email;
    private String name;
    private String pictureUrl;
}


