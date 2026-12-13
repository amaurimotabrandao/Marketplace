package com.amb.marketplace.identity.dto.request;

import com.amb.marketplace.base.BaseDto;
import com.amb.marketplace.identity.entity.BusinessEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class BusinessRequest extends BaseDto<BusinessEntity> {
    private String nome;
    private String password_hash;
    private boolean ativo;
 }
