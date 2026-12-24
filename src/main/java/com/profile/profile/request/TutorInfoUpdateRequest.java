package com.profile.profile.request;

import java.util.List;

public class TutorInfoUpdateRequest extends ProfileAddRequest{

    private List<Long> subjectIds;

    private List<Long> studentIds;

    private Long tutorUserId;

    public Long getTutorUserId() {
        return tutorUserId;
    }

    public void setTutorUserId(Long tutorUserId) {
        this.tutorUserId = tutorUserId;
    }
    
    public List<Long> getSubjectIds() {
        return subjectIds;
    }

    public void setSubjectIds(List<Long> subjectIds) {
        this.subjectIds = subjectIds;
    }

    public List<Long> getStudentIds() {
        return studentIds;
    }

    public void setStudentIds(List<Long> studentIds) {
        this.studentIds = studentIds;
    }
}
