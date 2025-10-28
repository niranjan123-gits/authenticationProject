package com.example.authify.io;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ProfileResponse {
    private String userId;
    private String name;
    private String email;
    private Boolean isAccountVerified;

    public void setUserId(String userId) {
        this.userId=userId;
    }
    public  String getuserId(){
        return userId;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email=email;

    }

    public String getEmail() {
        return email;
    }


    public Boolean getAccountVerified() {
        return isAccountVerified;
    }

    public void setAccountVerified(Boolean accountVerified) {
       this. isAccountVerified = accountVerified;
    }


}

