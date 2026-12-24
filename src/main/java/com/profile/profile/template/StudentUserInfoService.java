package com.profile.profile.template;

import com.profile.profile.request.StudentInfoUpdateRequest;
import com.profile.profile.response.StatusResponse;
import com.profile.profile.response.StudentResponse;

public interface StudentUserInfoService {

    public StatusResponse addStudentProfile(StudentInfoUpdateRequest studentRequest);

    public StatusResponse updateStudentProfile(StudentInfoUpdateRequest studentRequest);

    public StudentResponse fetchStudent(Long studentId);
}
