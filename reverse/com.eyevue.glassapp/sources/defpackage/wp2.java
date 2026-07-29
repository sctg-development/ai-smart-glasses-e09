package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class wp2 {
    public static final <T> T getValue(@dza AtomicReference<T> atomicReference) {
        return atomicReference.get();
    }

    public static /* synthetic */ void getValue$annotations(AtomicReference atomicReference) {
    }

    public static final <T> void loop(@dza AtomicReference<T> atomicReference, @dza wm6<? super AtomicReference<T>, ? super T, u1h> wm6Var) {
        while (true) {
            wm6Var.invoke(atomicReference, (Object) getValue(atomicReference));
        }
    }

    public static final <T> void setValue(@dza AtomicReference<T> atomicReference, T t) {
        atomicReference.set(t);
    }
}
