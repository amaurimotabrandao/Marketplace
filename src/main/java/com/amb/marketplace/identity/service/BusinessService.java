package com.amb.marketplace.identity.service;

import com.amb.marketplace.base.BaseService;
import com.amb.marketplace.identity.domain.BusinessDomain;
import com.amb.marketplace.identity.dto.request.BusinessRequest;
import com.amb.marketplace.identity.dto.response.BusinessResponse;
import com.amb.marketplace.identity.entity.BusinessEntity;
import com.amb.marketplace.identity.repository.BusinessRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BusinessService extends BaseService {

    private final BusinessDomain domain;
    private final BusinessRepository repository;

    public BusinessResponse save(BusinessRequest request) {
        BusinessEntity entity = request.toEntity();

        BusinessEntity save = repository.save(entity);

        return save.toDTO(BusinessResponse.class);
    }
}
