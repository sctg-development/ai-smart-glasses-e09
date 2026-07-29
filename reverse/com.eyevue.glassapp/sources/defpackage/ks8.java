package defpackage;

import androidx.lifecycle.o;

/* JADX INFO: loaded from: classes3.dex */
public final class ks8 {
    @dza
    public static final zr8 getLifecycleScope(@dza js8 js8Var) {
        t08.checkNotNullParameter(js8Var, "<this>");
        return o.getCoroutineScope(js8Var.getLifecycle());
    }
}
