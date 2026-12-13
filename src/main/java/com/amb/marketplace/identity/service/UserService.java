package com.amb.marketplace.identity.service;

import com.amb.marketplace.base.BaseService;
import com.amb.marketplace.identity.domain.UserDomain;
import com.amb.marketplace.identity.dto.request.UserRequest;
import com.amb.marketplace.identity.dto.response.UserResponse;
import com.amb.marketplace.identity.entity.UserEntity;
import com.amb.marketplace.identity.repository.UserRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService extends BaseService {

    private final UserRespository respository;
    private final UserDomain domain;

    public UserResponse save(UserRequest request) {
        UserEntity save = respository.save(request.toEntity());
        return save.toDTO(UserResponse.class);
    }
}
