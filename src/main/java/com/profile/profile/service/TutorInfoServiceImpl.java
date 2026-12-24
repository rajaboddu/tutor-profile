package com.profile.profile.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.profile.profile.bo.Profile;
import com.profile.profile.bo.TutorInfo;
import com.profile.profile.bo.TutorStudentMapping;
import com.profile.profile.bo.TutorSubjectMapping;
import com.profile.profile.repository.ProfileRepository;
import com.profile.profile.repository.TutorInfoRepository;
import com.profile.profile.repository.TutorStudentMappingRepository;
import com.profile.profile.request.TutorInfoUpdateRequest;
import com.profile.profile.request.TutorSubjectRequest;
import com.profile.profile.response.StatusResponse;
import com.profile.profile.response.StudentResponse;
import com.profile.profile.response.SubjectResponse;
import com.profile.profile.response.TutorResponse;
import com.profile.profile.template.TutorUserInfoService;

@Service
public class TutorInfoServiceImpl implements TutorUserInfoService{

    @Autowired
    private TutorStudentMappingRepository tutorStudentMappingRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private TutorInfoRepository tutorInfoRepository;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Transactional(readOnly = true)
    public TutorResponse fetchTutor(Long tutorId, boolean includeStudents) {
        try {
            List<TutorStudentMapping> tutorStudents = tutorStudentMappingRepository.findByTutorInfoId(tutorId);
            if(tutorStudents == null || tutorStudents.isEmpty()) {
                return null;
            }

            TutorResponse tutorData = new TutorResponse();
            tutorData.setTutorInfoId(tutorStudents.get(0).getId());
            tutorData.setFirstName(tutorStudents.get(0).getTutorInfo().getFirstName());
            tutorData.setLastName(tutorStudents.get(0).getTutorInfo().getLastName());
            tutorData.setGender(tutorStudents.get(0).getTutorInfo().getGender());
            tutorData.setDateOfBirth(tutorStudents.get(0).getTutorInfo().getDateOfBirth());
            if(tutorStudents.get(0).getTutorInfo().getProfile() != null) {
                tutorData.setProfileId(tutorStudents.get(0).getTutorInfo().getProfile().getId());
                tutorData.setUserName(tutorStudents.get(0).getTutorInfo().getProfile().getUserName());
            }

            if(includeStudents){
                List<StudentResponse> students = new ArrayList<>();
                if(tutorStudents != null && !tutorStudents.isEmpty()) {
                    students = tutorStudents.stream()
                        .map(student -> new StudentResponse(
                            student.getStudentInfo().getId(),
                            student.getStudentInfo().getFirstName(),
                            student.getStudentInfo().getLastName(),
                            student.getStudentInfo().getGender(),
                            student.getStudentInfo().getDateOfBirth(),
                            null,
                            student.getStudentInfo().getProfile().getId()
                        ))
                        .collect(Collectors.toList());
                }

                tutorData.setStudents(students);
            }

            List<SubjectResponse> subjects = restTemplate.exchange("http://192.168.1.50:8080/examsV1/subjects/getTutorSubjects?tutorId=" + tutorData.getProfileId(), HttpMethod.GET, null, new ParameterizedTypeReference<List<SubjectResponse>>(){}).getBody();
            tutorData.setSubjects(subjects);
            return tutorData;
        }catch(Exception e) {
            return null;
        }
    }

    @Transactional
    public StatusResponse addTutorProfile(TutorInfoUpdateRequest tutorRequest){
        try{
            Profile profile = new Profile();
            profile.setCreatedOn(new Date());
            profile.setModifiedOn(new Date());
            profile.setPassword(tutorRequest.getPassword());
            profile.setProfileType(tutorRequest.getProfileType());
            profile.setUserName(tutorRequest.getUserName());

            Profile savedProfile = profileRepository.save(profile);
            List<TutorSubjectMapping> tutorSubjects = new ArrayList<>();
                
            TutorInfo tutorInfo = new TutorInfo();
            tutorInfo.setFirstName(tutorRequest.getFirstName());
            tutorInfo.setLastName(tutorRequest.getLastName());
            tutorInfo.setGender(tutorRequest.getGender());
            tutorInfo.setDateOfBirth(tutorRequest.getDateOfBirth());
            tutorInfo.setCreatedOn(new Date());
            tutorInfo.setModifiedOn(new Date());
            tutorInfo.setProfile(savedProfile);

            if(tutorRequest.getSubjectIds() != null && !tutorRequest.getSubjectIds().isEmpty()) {
                for(Long subjectId : tutorRequest.getSubjectIds()){
                    TutorSubjectMapping tutorSubject = new TutorSubjectMapping();
                    tutorSubject.setTutorInfo(tutorInfo);
                    tutorSubject.setSubjectId(subjectId);
                    tutorSubjects.add(tutorSubject);
                }
                tutorInfo.setSubjects(tutorSubjects);
            }
            tutorInfoRepository.save(tutorInfo);
                

            if(tutorSubjects != null && !tutorSubjects.isEmpty()){
                TutorSubjectRequest tutorSubjectRequest = new TutorSubjectRequest();
                tutorSubjectRequest.setTutorId(savedProfile.getId());
                tutorSubjectRequest.setSubjectIds(tutorRequest.getSubjectIds());
               StatusResponse response = restTemplate.postForObject("http://192.168.1.50:8080/examsV1/subjects/addTutorSubject", tutorSubjectRequest, StatusResponse.class);
               // kafkaTemplate.send("tutor-subject", objectMapper.writeValueAsString(tutorSubjectRequest));
            }

            redisTemplate.opsForValue().set(profile.getUserName(), profile.getUserName());
            
            return new StatusResponse().withCode(200).withMsg("Sucessfully created.");
        }catch(Exception e){
            return new StatusResponse().withCode(500).withMsg("Error while creating." + e);
        }
    }

    @Transactional
    public StatusResponse updateTutorProfile(TutorInfoUpdateRequest tutorRequest){
        try{
            if(tutorRequest.getTutorUserId() == null)
                throw new Exception("Tutor user id is mandatory.");

            if(tutorRequest.getProfileId() == null)
                throw new Exception("Tutor profile id is mandatory.");

            Profile profile = profileRepository.findById(tutorRequest.getProfileId()).get();
            profile.setCreatedOn(new Date());
            profile.setModifiedOn(new Date());
            profile.setPassword(tutorRequest.getPassword());
            profile.setProfileType(tutorRequest.getProfileType());
            profile.setUserName(tutorRequest.getUserName());

            Profile savedProfile = profileRepository.save(profile);
            List<TutorSubjectMapping> tutorSubjects = new ArrayList<>();
                
            TutorInfo tutorInfo = tutorInfoRepository.findById(tutorRequest.getTutorUserId()).get();
            tutorInfo.setFirstName(tutorRequest.getFirstName());
            tutorInfo.setLastName(tutorRequest.getLastName());
            tutorInfo.setGender(tutorRequest.getGender());
            tutorInfo.setDateOfBirth(tutorRequest.getDateOfBirth());
            tutorInfo.setCreatedOn(new Date());
            tutorInfo.setModifiedOn(new Date());
            tutorInfo.setProfile(savedProfile);

            if(tutorRequest.getSubjectIds() != null && !tutorRequest.getSubjectIds().isEmpty()) {
                for(Long subjectId : tutorRequest.getSubjectIds()){
                    TutorSubjectMapping tutorSubject = new TutorSubjectMapping();
                    tutorSubject.setTutorInfo(tutorInfo);
                    tutorSubject.setSubjectId(subjectId);
                    tutorSubjects.add(tutorSubject);
                }
                tutorInfo.setSubjects(tutorSubjects);
            }
            tutorInfoRepository.save(tutorInfo);
                

            if(tutorSubjects != null && !tutorSubjects.isEmpty()){
                TutorSubjectRequest tutorSubjectRequest = new TutorSubjectRequest();
                tutorSubjectRequest.setTutorId(savedProfile.getId());
                tutorSubjectRequest.setSubjectIds(tutorRequest.getSubjectIds());
               StatusResponse response = restTemplate.postForObject("http://192.168.1.50:8080/examsV1/subjects/addTutorSubject", tutorSubjectRequest, StatusResponse.class);
               // kafkaTemplate.send("tutor-subject", objectMapper.writeValueAsString(tutorSubjectRequest));
            }

            redisTemplate.opsForValue().set(profile.getUserName(), profile.getUserName());

            return new StatusResponse().withCode(200).withMsg("Updated sucessfully.");
        }catch(Exception e){
            return new StatusResponse().withCode(500).withMsg("Error while creating." + e);
        }
    }

}
