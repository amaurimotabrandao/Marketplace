package com.amb.marketplace.identity.dto.response;

import com.amb.marketplace.base.BaseDto;
import com.amb.marketplace.identity.entity.BusinessEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class BusinessResponse extends BaseDto<BusinessEntity> {
    private UUID id;
    private String nome;
}
