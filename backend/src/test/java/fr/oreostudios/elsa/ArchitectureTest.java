package fr.oreostudios.elsa;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ArchitectureTest {
    @Test
    void verifiesModuleBoundaries() {
        ApplicationModules.of(ElsaApplication.class).verify();
    }
}
