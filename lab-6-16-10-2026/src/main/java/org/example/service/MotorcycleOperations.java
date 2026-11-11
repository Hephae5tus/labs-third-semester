package org.example.service;

public interface MotorcycleOperations {

    void engageKickstand();

    void retractKickstand();

    void attachSidecar();

    void detachSidecar();

    boolean isKickstandEngaged();

    boolean hasSidecarAttached();
}
