package com.profile.profile.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.profile.profile.bo.TutorStudentMapping;

@Repository
public interface TutorStudentMappingRepository extends CrudRepository<TutorStudentMapping, Long>{

    @EntityGraph(value = "student-tutor-profile", type = EntityGraphType.LOAD)
    public List<TutorStudentMapping> findByTutorInfoId(Long tutorInfoId);

    @EntityGraph(value = "student-tutor-profile", type = EntityGraphType.LOAD)
    public List<TutorStudentMapping> findByStudentInfoId(Long studentInfoId);

}
