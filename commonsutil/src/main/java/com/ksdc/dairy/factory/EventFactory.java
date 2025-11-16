package com.ksdc.dairy.factory;

public interface EventFactory<T, D> {
    T createEvent(D dto);
}
