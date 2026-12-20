
package com.amb.marketplace.base;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.modelmapper.ModelMapper;

import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseEntity {

    private static final ModelMapper MAPPER = new ModelMapper();

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false, updatable = false)
    protected UUID id;

    @Column(name = "business_id")
    protected UUID businessId;

    @Column(name = "user_id")
    protected UUID userId;

    protected LocalDateTime created = LocalDateTime.now();
    protected LocalDateTime updated;
    protected Boolean ativo = Boolean.TRUE;


    private static final ModelMapper UPDATE_MAPPER = createUpdateMapper();
    private static final ModelMapper PATCH_MAPPER = createPatchMapper();
    private static final Set<String> PROTECTED_FIELDS =
            Set.of("id", "businessId", "userId", "created", "updated");

    @PreUpdate
    protected void onUpdate() {
        this.updated = LocalDateTime.now();
    }

    public <T extends BaseDto<?>> T toDTO(Class<T> clazz) {
        return MAPPER.map(this, (Type) clazz);
    }

    private static ModelMapper createUpdateMapper() {
        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration().setPropertyCondition(ctx ->
                !PROTECTED_FIELDS.contains(
                        ctx.getMapping().getLastDestinationProperty().getName()));
        return mapper;
    }

    public void updateFrom(Object source) {
        UPDATE_MAPPER.map(source, this);
    }


    private static ModelMapper createPatchMapper() {
        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration().setPropertyCondition(ctx ->
                ctx.getSource() != null
                        && !PROTECTED_FIELDS.contains(
                        ctx.getMapping().getLastDestinationProperty().getName()));
        return mapper;
    }

    public void patchFrom(Object source) {
        PATCH_MAPPER.map(source, this);
    }
}
