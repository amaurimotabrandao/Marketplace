package com.amb.marketplace.identity.dto.response;

import com.amb.marketplace.base.BaseDto;
import com.amb.marketplace.identity.entity.UserEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse extends BaseDto<UserEntity> {
    private String nome;
    private String email;
    private boolean ativo;
}
