package com.amb.marketplace.identity.entity;

import com.amb.marketplace.base.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(schema = "marketplace", name = "business")
public class BusinessEntity extends BaseEntity {
    private String nome;
    private String foto;
    private String cnpj;

}
