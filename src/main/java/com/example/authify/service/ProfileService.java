package com.example.authify.service;

import com.example.authify.entity.UserEntity;
import com.example.authify.io.ProfileRequest;
import com.example.authify.io.ProfileResponse;
import com.example.authify.repository.UserRepository;
import org.hibernate.id.factory.internal.UUIDGenerationTypeStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Service
public class ProfileService {
    @Autowired
    private  UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public ProfileResponse createProfile(ProfileRequest request){
               UserEntity newProfile= convertToUserEntity(request);
               newProfile=userRepository.save(newProfile);
               return convertToProfileResponse(newProfile);
    }

    private ProfileResponse convertToProfileResponse(UserEntity newProfile) {
        ProfileResponse profile=new ProfileResponse();
        profile.setEmail(newProfile.getEmail());
        profile.setName(newProfile.getName());
        profile.setUserId(newProfile.getUserId());
        profile.setAccountVerified(newProfile.getAccountVerified());
        return profile;


    }

    private UserEntity convertToUserEntity(ProfileRequest request) {
         UserEntity user=new UserEntity();
         user.setEmail(request.getEmail());
         user.setName(request.getName());
         user.setUserId(String.valueOf(Math.abs(new Random().nextLong())));
         user.setPassword(passwordEncoder.encode(request.getPassword()));
         user.setAccountVerified(false);
         user.setResetOtp(String.valueOf(0L));
         user.setVerifyOtp(null);
         user.setVerifyOtpExpireAt(0L);
         return user;

    }
}
