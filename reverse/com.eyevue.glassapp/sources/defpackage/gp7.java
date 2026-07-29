package defpackage;

import androidx.lifecycle.f0;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@khh
public final class gp7 {

    @dza
    public final Map<wb8<?>, mhh<?>> a = new LinkedHashMap();

    public final <T extends jhh> void addInitializer(@dza wb8<T> wb8Var, @dza gm6<? super e63, ? extends T> gm6Var) {
        t08.checkNotNullParameter(wb8Var, "clazz");
        t08.checkNotNullParameter(gm6Var, "initializer");
        if (!this.a.containsKey(wb8Var)) {
            this.a.put(wb8Var, new mhh<>(wb8Var, gm6Var));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + shh.getCanonicalName(wb8Var) + jo7.c).toString());
    }

    @dza
    public final f0.c build() {
        return rhh.a.createInitializerFactory$lifecycle_viewmodel_release(this.a.values());
    }
}
