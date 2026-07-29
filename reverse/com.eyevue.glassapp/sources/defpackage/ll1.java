package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class ll1 {
    public static final boolean a;

    static {
        boolean z;
        try {
            Class.forName("java.lang.ClassValue");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        a = z;
    }

    @dza
    public static final <T> aje<T> createCache(@dza gm6<? super wb8<?>, ? extends tc8<T>> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "factory");
        return a ? new fz1(gm6Var) : new mp2(gm6Var);
    }

    @dza
    public static final <T> uzb<T> createParametrizedCache(@dza wm6<? super wb8<Object>, ? super List<? extends uc8>, ? extends tc8<T>> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "factory");
        return a ? new iz1(wm6Var) : new np2(wm6Var);
    }
}
