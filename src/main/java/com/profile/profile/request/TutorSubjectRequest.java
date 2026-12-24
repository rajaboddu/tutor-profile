package com.profile.profile.request;

import java.util.List;

public class TutorSubjectRequest {

    private Long tutorId;
    private List<Long> subjectIds;

   
    public Long getTutorId() {
        return tutorId;
    }
    public void setTutorId(Long tutorId) {
        this.tutorId = tutorId;
    }
    public List<Long> getSubjectIds() {
        return subjectIds;
    }
    public void setSubjectIds(List<Long> subjectIds) {
        this.subjectIds = subjectIds;
    }
    
}
