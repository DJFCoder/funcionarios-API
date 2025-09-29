package com.api.senac.service.updater;

public interface EntityUpdater<E, D> {
    void updateEntity(E entity, D dto);
}
