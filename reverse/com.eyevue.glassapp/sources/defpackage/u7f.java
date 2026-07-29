package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nActualJvm.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActualJvm.jvm.kt\nandroidx/compose/runtime/SnapshotThreadLocal\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,146:1\n89#2:147\n*S KotlinDebug\n*F\n+ 1 ActualJvm.jvm.kt\nandroidx/compose/runtime/SnapshotThreadLocal\n*L\n74#1:147\n*E\n"})
public final class u7f<T> {
    public static final int d = 8;

    @dza
    public final AtomicReference<u8g> a = new AtomicReference<>(v8g.getEmptyThreadMap());

    @dza
    public final Object b = new Object();

    @k1b
    public T c;

    @k1b
    public final T get() {
        long id = Thread.currentThread().getId();
        return id == de.getMainThreadId() ? this.c : (T) this.a.get().get(id);
    }

    public final void set(@k1b T t) {
        long id = Thread.currentThread().getId();
        if (id == de.getMainThreadId()) {
            this.c = t;
            return;
        }
        synchronized (this.b) {
            u8g u8gVar = this.a.get();
            if (u8gVar.trySet(id, t)) {
                return;
            }
            this.a.set(u8gVar.newWith(id, t));
            u1h u1hVar = u1h.a;
        }
    }
}
