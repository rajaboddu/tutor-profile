package com.profile.profile.bo;


import java.util.Date;
import java.util.List;

import com.profile.profile.enums.Gender;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.NamedEntityGraphs;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TUTOR_INFO")
@NamedEntityGraphs({
    @NamedEntityGraph(name = "profile", attributeNodes = {@NamedAttributeNode(value = "profile")}),
    @NamedEntityGraph(name = "subjects", attributeNodes = {@NamedAttributeNode(value = "subjects")})
})
public class TutorInfo {

    @Id
    @Column(name = "TUTOR_INFO_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

    @Column(name = "GENDER")
    private Gender gender;

    @Column(name = "DATE_OF_BIRTH")
    private Date dateOfBirth;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PROFILE_ID")
    private Profile profile;

    @OneToMany(fetch = FetchType.LAZY, orphanRemoval = true, mappedBy = "tutorInfo", cascade = CascadeType.ALL)
    private List<TutorSubjectMapping> subjects;

    @Column(name = "CREATED_ON")
    private Date createdOn;

    @Column(name = "MODIFIED_ON")
    private Date modifiedOn;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public List<TutorSubjectMapping> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<TutorSubjectMapping> subjects) {
        this.subjects = subjects;
    }

    public Date getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(Date createdOn) {
        this.createdOn = createdOn;
    }

    public Date getModifiedOn() {
        return modifiedOn;
    }

    public void setModifiedOn(Date modifiedOn) {
        this.modifiedOn = modifiedOn;
    }

}
