package fr.oreostudios.elsa.action;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ActionPolicyTest {
    @Test
    void stopOverridesAllActions() {
        var policy = new ActionPolicy();
        for (var kind : ActionKind.values()) assertFalse(policy.permits(kind, true));
    }

    @Test
    void externalActionsAreDeniedByDefault() {
        var policy = new ActionPolicy();
        assertTrue(policy.permits(ActionKind.INTERNAL_REFLECTION, false));
        assertFalse(policy.permits(ActionKind.SPEAK, false));
        assertFalse(policy.permits(ActionKind.NETWORK, false));
        assertFalse(policy.permits(ActionKind.DEVICE_CONTROL, false));
    }
}
