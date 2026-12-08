package toni.redirected.playtest;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Playtest check: loads every class the mixin config has a mixin for, so that each mixin is applied now and a broken
 * one shows up in the log instead of only when the game happens to reach that class.
 */
public final class MixinAudit {
    private MixinAudit() {
    }

    public static String run(List<String> failures) {
        ClassLoader loader = MixinAudit.class.getClassLoader();
        int mixins = 0, targets = 0;
        try (InputStream in = loader.getResourceAsStream("redirected.mixins.json")) {
            JsonObject config = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
            String pkg = config.get("package").getAsString();
            List<String> names = new ArrayList<>();
            for (String list : new String[] {"mixins", "client"}) {
                for (JsonElement e : config.getAsJsonArray(list)) names.add(e.getAsString());
            }
            for (String name : names) {
                String path = (pkg + "." + name).replace('.', '/') + ".class";
                try (InputStream bytes = loader.getResourceAsStream(path)) {
                    if (bytes == null) {
                        failures.add("no class " + name);
                        continue;
                    }
                    mixins++;
                    ClassNode node = new ClassNode();
                    new ClassReader(bytes).accept(node, ClassReader.SKIP_CODE);
                    for (String target : targetsOf(node)) {
                        targets++;
                        try {
                            Class.forName(target, false, loader);
                        } catch (Throwable t) {
                            failures.add(name + " -> " + target + ": " + t);
                        }
                    }
                }
            }
        } catch (Throwable t) {
            failures.add("audit: " + t);
        }
        return mixins + " mixins, " + targets + " targets, " + failures.size() + " failed";
    }

    private static List<String> targetsOf(ClassNode node) {
        List<String> out = new ArrayList<>();
        if (node.invisibleAnnotations == null) return out;
        for (AnnotationNode annotation : node.invisibleAnnotations) {
            if (!annotation.desc.equals("Lorg/spongepowered/asm/mixin/Mixin;") || annotation.values == null) continue;
            for (int i = 0; i + 1 < annotation.values.size(); i += 2) {
                Object key = annotation.values.get(i), value = annotation.values.get(i + 1);
                if (!(value instanceof List<?> list)) continue;
                for (Object o : list) {
                    if (key.equals("value") && o instanceof Type type) out.add(type.getClassName());
                    if (key.equals("targets") && o instanceof String s) out.add(s.replace('/', '.'));
                }
            }
        }
        return out;
    }
}
