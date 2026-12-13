
package com.amb.marketplace.base;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.modelmapper.config.Configuration;

public final class ClassUtils {

    private static final ModelMapper MODEL_MAPPER = new ModelMapper();

    private ClassUtils() {
    }

    public static <D> D convert(Object source, Class<D> destinationClass) {

        if (source == null) {
            return null;
        }

        if (source instanceof BaseDto<?>
                && BaseEntity.class.isAssignableFrom(destinationClass)) {

            return (D) convertDtoToEntity(
                    (BaseDto<?>) source,
                    (Class<? extends BaseEntity>) destinationClass
            );
        }

        return MODEL_MAPPER.map(source, destinationClass);
    }


    private static <S extends BaseDto<?>, E extends BaseEntity>
    E convertDtoToEntity(S source, Class<E> destinationClass) {

        Class<S> sourceClass = (Class<S>) source.getClass();

        TypeMap<S, E> typeMap = MODEL_MAPPER.getTypeMap(
                sourceClass,
                destinationClass
        );

        if (typeMap == null) {

            Configuration configuration =
                    MODEL_MAPPER.getConfiguration().copy();

            configuration.setAmbiguityIgnored(true);

            typeMap = MODEL_MAPPER.createTypeMap(
                    sourceClass,
                    destinationClass,
                    configuration
            );

            typeMap.addMappings(mapper ->
                    mapper.skip(E::setId)
            );
        }

        return typeMap.map(source);
    }
}
