package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public final class n57<T> extends WeakReference<T> {

    @cb8
    public final int a;

    public n57(T t, @k1b ReferenceQueue<T> referenceQueue) {
        super(t, referenceQueue);
        this.a = t != null ? t.hashCode() : 0;
    }
}
