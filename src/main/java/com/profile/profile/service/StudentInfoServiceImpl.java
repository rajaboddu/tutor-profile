package com.profile.profile.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.profile.profile.bo.Profile;
import com.profile.profile.bo.StudentInfo;
import com.profile.profile.bo.TutorInfo;
import com.profile.profile.bo.TutorStudentMapping;
import com.profile.profile.repository.ProfileRepository;
import com.profile.profile.repository.StudentInfoRepository;
import com.profile.profile.repository.TutorInfoRepository;
import com.profile.profile.repository.TutorStudentMappingRepository;
import com.profile.profile.request.StudentInfoUpdateRequest;
import com.profile.profile.response.StatusResponse;
import com.profile.profile.response.StudentResponse;
import com.profile.profile.response.TutorResponse;

@Service
public class StudentInfoServiceImpl {

    @Autowired
    private TutorStudentMappingRepository tutorStudentMappingRepository;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private StudentInfoRepository studentInfoRepository;

    @Autowired
    private TutorInfoRepository tutorInfoRepository;

    @Transactional
    public StatusResponse addStudentProfile(StudentInfoUpdateRequest studentRequest){
        try{
            Profile profile = new Profile();
            profile.setCreatedOn(new Date());
            profile.setModifiedOn(new Date());
            profile.setPassword(studentRequest.getPassword());
            profile.setProfileType(studentRequest.getProfileType());
            profile.setUserName(studentRequest.getUserName());

            Profile savedProfile = profileRepository.save(profile);
 
            StudentInfo studentInfo = new StudentInfo();
            studentInfo.setFirstName(studentRequest.getFirstName());
            studentInfo.setLastName(studentRequest.getLastName());
            studentInfo.setGender(studentRequest.getGender());
            studentInfo.setDateOfBirth(studentRequest.getDateOfBirth());
            studentInfo.setProfile(savedProfile);
            studentInfo.setCreatedOn(new Date());
            studentInfo.setModifiedOn(new Date());
            studentInfoRepository.save(studentInfo);

            if(studentRequest.getTutorIds() != null && !studentRequest.getTutorIds().isEmpty()) {
                for(Long tutorId : studentRequest.getTutorIds()) {
                    TutorInfo tutorInfo = tutorInfoRepository.findById(tutorId).orElse(null);
                    TutorStudentMapping tutorStudentMapping = new TutorStudentMapping();
                    tutorStudentMapping.setTutorInfo(tutorInfo);
                    tutorStudentMapping.setStudentInfo(studentInfo);
                    tutorStudentMapping.setCreatedOn(new Date());
                    tutorStudentMapping.setModifiedOn(new Date());
                    tutorStudentMappingRepository.save(tutorStudentMapping);
                }
            }
                
            redisTemplate.opsForValue().set(profile.getUserName(), profile.getUserName());
            
            return new StatusResponse().withCode(200).withMsg("Sucessfully created.");
        }catch(Exception e){
            return new StatusResponse().withCode(500).withMsg("Error while creating." + e);
        }
    }

    @Transactional
    public StatusResponse updateStudentProfile(StudentInfoUpdateRequest studentRequest){
        try{
            if(studentRequest.getStudentUserId() == null)
                throw new Exception("Student user id is mandatory.");

            if(studentRequest.getProfileId() == null)
                throw new Exception("Student profile id is mandatory.");

            Profile profile = profileRepository.findById(studentRequest.getProfileId()).get();
            profile.setCreatedOn(new Date());
            profile.setModifiedOn(new Date());
            profile.setPassword(studentRequest.getPassword());
            profile.setUserName(studentRequest.getUserName());

            Profile savedProfile = profileRepository.save(profile);
 
            StudentInfo studentInfo = studentInfoRepository.findById(studentRequest.getStudentUserId()).get();
            studentInfo.setFirstName(studentRequest.getFirstName());
            studentInfo.setLastName(studentRequest.getLastName());
            studentInfo.setGender(studentRequest.getGender());
            studentInfo.setDateOfBirth(studentRequest.getDateOfBirth());
            studentInfo.setProfile(savedProfile);
            studentInfo.setCreatedOn(new Date());
            studentInfo.setModifiedOn(new Date());
            studentInfoRepository.save(studentInfo);

            if(studentRequest.getTutorIds() != null && !studentRequest.getTutorIds().isEmpty()) {
                for(Long tutorId : studentRequest.getTutorIds()) {
                    TutorInfo tutorInfo = tutorInfoRepository.findById(tutorId).orElse(null);
                    TutorStudentMapping tutorStudentMapping = new TutorStudentMapping();
                    tutorStudentMapping.setTutorInfo(tutorInfo);
                    tutorStudentMapping.setStudentInfo(studentInfo);
                    tutorStudentMapping.setCreatedOn(new Date());
                    tutorStudentMapping.setModifiedOn(new Date());
                    tutorStudentMappingRepository.save(tutorStudentMapping);
                }
            }
                
            redisTemplate.opsForValue().set(profile.getUserName(), profile.getUserName());
            
            return new StatusResponse().withCode(200).withMsg("Updated sucessfully.");
        }catch(Exception e){
            return new StatusResponse().withCode(500).withMsg("Error while updating " + e);
        }
    }

    @Transactional(readOnly = true)
    public StudentResponse fetchStudent(Long studentId) {
        try {
            List<TutorStudentMapping> tutorStudents = tutorStudentMappingRepository.findByStudentInfoId(studentId);
            if(tutorStudents == null || tutorStudents.isEmpty()) {
                return null;
            }

            List<TutorResponse> tutorData = new ArrayList<>();
            if(tutorStudents != null && !tutorStudents.isEmpty()) {
                tutorData = tutorStudents.stream()
                    .map(tutor -> new TutorResponse(
                        tutor.getTutorInfo().getProfile().getId(),
                        tutor.getTutorInfo().getProfile().getUserName(),
                        tutor.getTutorInfo().getId(),
                        tutor.getTutorInfo().getFirstName(),
                        tutor.getTutorInfo().getLastName(), 
                        tutor.getTutorInfo().getGender(),
                        tutor.getTutorInfo().getDateOfBirth()
                    ))
                    .collect(Collectors.toList());
            }

            StudentResponse studentData = new StudentResponse(
                tutorStudents.get(0).getStudentInfo().getId(),
                tutorStudents.get(0).getStudentInfo().getFirstName(),
                tutorStudents.get(0).getStudentInfo().getLastName(),
                tutorStudents.get(0).getStudentInfo().getGender(),
                tutorStudents.get(0).getStudentInfo().getDateOfBirth(),
                tutorData,
                tutorStudents.get(0).getStudentInfo().getProfile().getId()
            );

            return studentData;
        }catch(Exception e) {
            return null;
        }
    }

}
