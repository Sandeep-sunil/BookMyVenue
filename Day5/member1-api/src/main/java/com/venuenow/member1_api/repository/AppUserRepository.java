package com.venuenow.member1_api.repository;

import com.venuenow.member1_api.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

}