package com.profile.profile.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.profile.profile.bo.StudentInfo;

@Repository
public interface StudentInfoRepository extends CrudRepository<StudentInfo, Long>{

    public StudentInfo findByProfile_Id(Long profileId);
}
