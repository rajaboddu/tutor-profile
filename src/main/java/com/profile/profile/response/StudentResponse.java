package com.profile.profile.response;

import java.util.Date;
import java.util.List;

import com.profile.profile.enums.Gender;

public class StudentResponse {

    private Long studentInfoId;

    private String firstName;

    private String lastName;

    private Gender gender;

    private Date dateOfBirth;

    private List<TutorResponse> tutor;

    private long profileId;

    public StudentResponse() {
    }

    public StudentResponse(Long studentInfoId, String firstName, String lastName, Gender gender, Date dateOfBirth,
            List<TutorResponse> tutor, long profileId) {
        this.studentInfoId = studentInfoId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.tutor = tutor;
        this.profileId = profileId;
    }

    public Long getStudentInfoId() {
        return studentInfoId;
    }

    public void setStudentInfoId(Long studentInfoId) {
        this.studentInfoId = studentInfoId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public List<TutorResponse> getTutor() {
        return tutor;
    }

    public void setTutor(List<TutorResponse> tutor) {
        this.tutor = tutor;
    }

    public long getProfileId() {
        return profileId;
    }

    public void setProfileId(long profileId) {
        this.profileId = profileId;
    }

}
