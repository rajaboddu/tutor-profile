package com.profile.profile.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.profile.profile.bo.TutorInfo;

@Repository
public interface TutorInfoRepository extends CrudRepository<TutorInfo, Long>{

    public TutorInfo findByProfile_Id(Long profileId);

}
