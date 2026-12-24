package com.profile.profile.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.profile.profile.bo.Profile;

@Repository
public interface ProfileRepository extends CrudRepository<Profile, Long>{

    public Profile findByUserName(String userName);

    public Optional<Profile> findById(Long id);
    
}