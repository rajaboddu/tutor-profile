package com.profile.profile.request;

import java.util.Date;

import com.profile.profile.enums.Gender;

public class UpdateProfileRequest {

    private String userName;
    private String password;
    private String newPassword;
    private Long[] subjectIds;
    private Long profileId;
    private String fullName;
    private Date dateOfBirth;
    private String contactNumber;
    private Gender gender;

    //getters and setters
    public String getUserName() {
        return userName;        
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public Long[] getSubjectIds() {
        return subjectIds;
    }

    public void setSubjectIds(Long[] subjectIds) {
        this.subjectIds = subjectIds;
    }

    public Long getProfileId() {
        return profileId;
    }

    public void setProfileId(Long profileId) {
        this.profileId = profileId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }
}