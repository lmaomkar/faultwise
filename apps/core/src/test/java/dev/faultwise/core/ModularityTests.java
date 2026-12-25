package dev.faultwise.core;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

/** Fails the build if a module uses another module's internals, or modules form a cycle. */
class ModularityTests {

    private final ApplicationModules modules =
        ApplicationModules.of(FaultwiseCoreApplication.class);

    @Test
    void modulesRespectTheirBorders() {
        modules.verify();
    }
}
