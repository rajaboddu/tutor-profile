package com.profile.profile.request;

import java.util.List;

public class StudentInfoUpdateRequest extends ProfileAddRequest{

    private List<Long> tutorIds;

    private Long studentUserId;

    public List<Long> getTutorIds() {
        return tutorIds;
    }

    public void setTutorIds(List<Long> tutorIds) {
        this.tutorIds = tutorIds;
    }

    public Long getStudentUserId() {
        return studentUserId;
    }

    public void setStudentUserId(Long studentUserId) {
        this.studentUserId = studentUserId;
    }

}
