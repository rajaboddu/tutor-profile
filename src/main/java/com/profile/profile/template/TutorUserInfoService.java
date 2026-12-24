package com.profile.profile.template;

import com.profile.profile.request.TutorInfoUpdateRequest;
import com.profile.profile.response.StatusResponse;
import com.profile.profile.response.TutorResponse;

public interface TutorUserInfoService {

    public StatusResponse addTutorProfile(TutorInfoUpdateRequest tutorRequest);

    public StatusResponse updateTutorProfile(TutorInfoUpdateRequest tutorRequest);

    public TutorResponse fetchTutor(Long tutorId, boolean includeStudents);
}
