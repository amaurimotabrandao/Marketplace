package com.amb.marketplace.base.config;

import com.amb.marketplace.base.BaseEntity;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
public class MapperConfig {

    private static final Set<String> PROTECTED_FIELDS =
            Set.of("id", "created");
    //Set.of("id", "businessId", "userId", "created", "updated");

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();

        mapper.getConfiguration().setPropertyCondition(context -> {
            boolean destinoEhEntidade = BaseEntity.class
                    .isAssignableFrom(context.getParent() != null
                            ? context.getParent().getDestinationType()
                            : context.getDestinationType());

            if (!destinoEhEntidade) return true;

            String campo = context.getMapping().getLastDestinationProperty().getName();
            return !PROTECTED_FIELDS.contains(campo);
        });

        return mapper;
    }
}
