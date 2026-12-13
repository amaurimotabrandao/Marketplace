package com.amb.marketplace.identity.dto.request;

import com.amb.marketplace.base.BaseDto;
import com.amb.marketplace.identity.entity.UserEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest extends BaseDto<UserEntity> {
    private String nome;
    private String email;
    private String password_hash;
    private boolean ativo;
}
