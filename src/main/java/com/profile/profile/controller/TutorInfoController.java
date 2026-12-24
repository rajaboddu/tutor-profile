package com.profile.profile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.profile.profile.request.TutorInfoUpdateRequest;
import com.profile.profile.response.StatusResponse;
import com.profile.profile.response.TutorResponse;
import com.profile.profile.template.TutorUserInfoService;


@RestController
@RequestMapping(path = "/tutor")
public class TutorInfoController {

    @Autowired
    private TutorUserInfoService tutorInfoService;

    @GetMapping("/{tutorId}")
    public TutorResponse fetchTutor(@PathVariable Long tutorId, 
            @RequestParam(required = false, defaultValue = "false") boolean includeStudents) {
        return tutorInfoService.fetchTutor(tutorId, includeStudents);
    }

    @PutMapping("/{tutorId}")
    public StatusResponse updateTutorProfile(@PathVariable Long tutorId,
            @RequestBody TutorInfoUpdateRequest tutorRequest) {
        tutorRequest.setTutorUserId(tutorId); 
        return tutorInfoService.updateTutorProfile(tutorRequest);
    }

    @PostMapping
    public StatusResponse addStudentProfile(@RequestBody TutorInfoUpdateRequest tutorRequest) {
        return tutorInfoService.addTutorProfile(tutorRequest);
    }


}
