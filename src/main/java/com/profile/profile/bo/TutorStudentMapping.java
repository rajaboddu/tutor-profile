package com.profile.profile.bo;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.NamedEntityGraphs;
import jakarta.persistence.NamedSubgraph;
import jakarta.persistence.Table;

@Entity
@Table(name = "TUTOR_STUDENT_MAPPING")
@NamedEntityGraphs({
    @NamedEntityGraph(name = "student-tutor-profile", attributeNodes = {
    @NamedAttributeNode(value = "studentInfo", subgraph = "student-profile" ),
    @NamedAttributeNode(value = "tutorInfo", subgraph = "tutor-profile")},
    subgraphs = {
        @NamedSubgraph(name = "student-profile", attributeNodes = {
            @NamedAttributeNode("profile")
        }),
         @NamedSubgraph(name = "tutor-profile", attributeNodes = {
            @NamedAttributeNode("profile")
        })
    })
})
public class TutorStudentMapping {

    @Id
    @Column(name = "TUTOR_STUDENT_MAPPING_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TUTOR_INFO_ID")
    private TutorInfo tutorInfo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "STUDENT_INFO_ID")
    private StudentInfo studentInfo;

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

    public TutorInfo getTutorInfo() {
        return tutorInfo;
    }

    public void setTutorInfo(TutorInfo tutorInfo) {
        this.tutorInfo = tutorInfo;
    }

    public StudentInfo getStudentInfo() {
        return studentInfo;
    }

    public void setStudentInfo(StudentInfo studentInfo) {
        this.studentInfo = studentInfo;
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
