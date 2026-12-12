package gdx.liftoff.teavm;

import org.teavm.extension.Autoregistered;
import org.teavm.extension.introspect.IntrospectMethod;
import org.teavm.extension.spi.reflection.SimpleReflectionPolicy;
import com.github.xpenatan.gdx.teavm.backends.shared.config.reflection.GdxReflectionHelper;

/**
 * Applies reflection defaults from gdx-teavm 1.6.2 and earlier.
 * Does not preserve classes, which is a separate step.
 * See the <a href="https://github.com/xpenatan/gdx-teavm/blob/1.7.1/docs/usage.md#reflection">gdx-teavm docs</a> for more.
 */
@Autoregistered
public class AppReflectionPolicy extends SimpleReflectionPolicy {
    @Override
    protected void setup() {
        GdxReflectionHelper.applyDefaults(this::selectClasses);

    }

    private void process(String className){
        selectClass(className)
            .foundByName()
            .reflectableFields(field -> true)
            .reflectableMethods(AppReflectionPolicy::hasZeroArgConstructor);
    }

    private static boolean hasZeroArgConstructor(IntrospectMethod method) {
        return method.isConstructor() && withParameterCount(0).test(method);
    }
}
