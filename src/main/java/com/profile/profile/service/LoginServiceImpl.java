package com.profile.profile.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.profile.profile.bo.Profile;
import com.profile.profile.bo.StudentInfo;
import com.profile.profile.bo.TutorInfo;
import com.profile.profile.enums.ProfileType;
import com.profile.profile.repository.ProfileRepository;
import com.profile.profile.repository.StudentInfoRepository;
import com.profile.profile.repository.TutorInfoRepository;
import com.profile.profile.request.LoginRequest;
import com.profile.profile.response.LoginResponse;
import com.profile.profile.template.LoginService;

@Service
public class LoginServiceImpl implements LoginService{

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private TutorInfoRepository tutorInfoRepository;

    @Autowired
    private StudentInfoRepository studentInfoRepository;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest loginRequest){
        LocalDate currentDate = LocalDate.now();
        try {
            if (loginRequest == null || loginRequest.getUserName() == null || loginRequest.getPassword() == null) {
                return new LoginResponse();
            }

            Profile profile = profileRepository.findByUserName(loginRequest.getUserName());
            if (profile == null) {
                return new LoginResponse();
            }

            if (!loginRequest.getPassword().equals(profile.getPassword())) {
                return new LoginResponse();
            }

            redisTemplate.opsForValue().set("login:" + profile.getUserName(), profile.getId());

            LoginResponse response = new LoginResponse();
            response.setProfileId(profile.getId());
            response.setUserName(profile.getUserName());
            response.setProfileType(profile.getProfileType());
            if(profile.getProfileType().equals(ProfileType.Tutor)){
                TutorInfo tutorInfo = tutorInfoRepository.findByProfile_Id(profile.getId());
                response.setTutorInfoId(tutorInfo.getId());
            }
            else if(profile.getProfileType().equals(ProfileType.Student)){
                StudentInfo studentInfo = studentInfoRepository.findByProfile_Id(profile.getId());
                response.setStudentInfoId(studentInfo.getId());
            }

            return response;
        } catch (Exception e) {
            return new LoginResponse();
        }
    }

    @Transactional(readOnly = true)
    public boolean checkUserExists(String userName){

        if(redisTemplate.hasKey(userName))
            return true;

        Profile profile = profileRepository.findByUserName(userName);
        if(profile != null && profile.getUserName().equals(userName))
            return true;
        return false;
    }
}
