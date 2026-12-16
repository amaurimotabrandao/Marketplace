package com.amb.marketplace.base;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.core.ResolvableType;

import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
public abstract class BaseDto<E extends BaseEntity> implements Serializable {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    protected UUID id;

    @Schema(description = "UUID da empresa que foi cadastrada esse registro", example = "11111111-1111-1111-1111-111111111111")
    protected String businessId;

    @Schema(description = "UUID do usuário que gravou o registro", example = "22222222-2222-2222-2222-222222222222")
    protected String userId;

    @Schema(description = "Indica se o produto está ativo (true) ou inativo (false)", example = "true")
    @NotNull(groups = {ValidationGroups.Create.class, ValidationGroups.Update.class, ValidationGroups.Patch.class})
    private Boolean ativo = Boolean.TRUE;

    @SuppressWarnings("unchecked")
    public E toEntity() {

        Class<E> entityClass = (Class<E>) ResolvableType
                .forClass(getClass())
                .as(BaseDto.class)
                .getGeneric(0)
                .resolve();

        if (entityClass == null) {
            throw new IllegalStateException(
                    "Não foi possível identificar a classe da entidade."
            );
        }

        return ClassUtils.convert(this, entityClass);
    }
}