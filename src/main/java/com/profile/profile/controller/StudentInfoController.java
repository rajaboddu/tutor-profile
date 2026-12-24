package com.profile.profile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.profile.profile.request.StudentInfoUpdateRequest;
import com.profile.profile.response.StatusResponse;
import com.profile.profile.response.StudentResponse;
import com.profile.profile.service.StudentInfoServiceImpl;

@RestController
@RequestMapping(path = "/student")
public class StudentInfoController {

    @Autowired
    private StudentInfoServiceImpl studentInfoServiceImpl;

    @GetMapping("/{studentId}")
    public StudentResponse fetchStudent(@PathVariable Long studentId) {
        return studentInfoServiceImpl.fetchStudent(studentId);
    }

    @PutMapping("/{studentId}")
    public StatusResponse updateStudentProfile(@PathVariable Long studentId,
            @RequestBody StudentInfoUpdateRequest studentRequest) {

        studentRequest.setStudentUserId(studentId); // ensure ID is set
        return studentInfoServiceImpl.updateStudentProfile(studentRequest);
    }

    @PostMapping
    public StatusResponse addStudentProfile(@RequestBody StudentInfoUpdateRequest studentRequest) {
        return studentInfoServiceImpl.addStudentProfile(studentRequest);
    }

}
