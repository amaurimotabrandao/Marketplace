package com.amb.marketplace.identity.entity;

import com.amb.marketplace.base.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "marketplace", name = "user")
@Getter
@Setter
public class UserEntity extends BaseEntity {
    private String nome;
    private String email;
    private String password_hash;
    private boolean ativo;
}
