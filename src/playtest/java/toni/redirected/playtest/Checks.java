package toni.redirected.playtest;

import ol1v3.comparator.api.CheckSet;

import java.util.ArrayList;
import java.util.List;

/** Redirected's playtest checks (dev/playtest/client/audit.txt). Only part of dev runs, never of the release jar. */
public final class Checks implements CheckSet {
    @Override
    public void register() {
        // names nobody knows throw like in vanilla (Iron's Spells catches that), known ones are found
        ol1v3.comparator.api.Checks.register("unknown_slot_throws", () -> {
            var head = net.minecraft.world.entity.EquipmentSlot.byName("head");
            if (head != net.minecraft.world.entity.EquipmentSlot.HEAD) return ol1v3.comparator.api.Checks.result(false, "head is " + head);
            try {
                return ol1v3.comparator.api.Checks.result(false, "returned " + net.minecraft.world.entity.EquipmentSlot.byName("spellbook"));
            } catch (IllegalArgumentException e) {
                return ol1v3.comparator.api.Checks.result(true, e.getMessage());
            }
        });
        // every mixin in the mixin config can be applied: its target classes load
        ol1v3.comparator.api.Checks.register("redirected_audit", () -> {
            List<String> failures = new ArrayList<>();
            String summary = MixinAudit.run(failures);
            failures.forEach(f -> toni.redirected.Redirected.LOG.error("[audit] {}", f));
            return ol1v3.comparator.api.Checks.result(failures.isEmpty(), summary + (failures.isEmpty() ? "" : ": " + failures.get(0)));
        });
    }
}
