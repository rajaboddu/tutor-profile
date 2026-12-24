package com.profile.profile.response;

import java.util.Date;
import java.util.List;

import com.profile.profile.enums.Gender;

public class TutorResponse {

    private Long profileId;

    private String userName;

    private Long tutorInfoId;

    private String firstName;

    private String lastName;

    private Gender gender;

    private Date dateOfBirth;

    private List<StudentResponse> students;

    private List<SubjectResponse> subjects;

    public TutorResponse() {
    }

    public TutorResponse(Long profileId, String userName, Long tutorInfoId, String firstName, String lastName, Gender gender, Date dateOfBirth) {
        this.profileId = profileId;
        this.userName = userName;
        this.tutorInfoId = tutorInfoId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
    }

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

    public Long getTutorInfoId() {
        return tutorInfoId;
    }

    public void setTutorInfoId(Long tutorInfoId) {
        this.tutorInfoId = tutorInfoId;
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

    public List<StudentResponse> getStudents() {
        return students;
    }

    public void setStudents(List<StudentResponse> students) {
        this.students = students;
    }

    public List<SubjectResponse> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<SubjectResponse> subjects) {
        this.subjects = subjects;
    }
}
