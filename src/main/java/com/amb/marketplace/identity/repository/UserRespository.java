package com.amb.marketplace.identity.repository;

import com.amb.marketplace.identity.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRespository extends JpaRepository<UserEntity, UUID> {

}
