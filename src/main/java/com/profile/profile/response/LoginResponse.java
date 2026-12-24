package com.profile.profile.response;

import com.profile.profile.enums.ProfileType;

public class LoginResponse {

    private Long profileId;
    private String userName;
    private ProfileType profileType;
    private Long tutorInfoId;
    private Long studentInfoId;

    public Long getProfileId() {
        return profileId;
    }

    public void setProfileId(Long profileId) {
        this.profileId = profileId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public ProfileType getProfileType() {
        return profileType;
    }

    public void setProfileType(ProfileType profileType) {
        this.profileType = profileType;
    }

    public Long getTutorInfoId() {
        return tutorInfoId;
    }

    public void setTutorInfoId(Long tutorInfoId) {
        this.tutorInfoId = tutorInfoId;
    }

    public Long getStudentInfoId() {
        return studentInfoId;
    }

    public void setStudentInfoId(Long studentInfoId) {
        this.studentInfoId = studentInfoId;
    }

}
