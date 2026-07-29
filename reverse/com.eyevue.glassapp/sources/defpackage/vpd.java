package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class vpd<T> implements l1f<T> {
    public final AtomicReference<o84> a;
    public final l1f<? super T> b;

    public vpd(AtomicReference<o84> parent, l1f<? super T> downstream) {
        this.a = parent;
        this.b = downstream;
    }

    @Override // defpackage.l1f
    public void onError(Throwable e) {
        this.b.onError(e);
    }

    @Override // defpackage.l1f
    public void onSubscribe(o84 d) {
        c94.replace(this.a, d);
    }

    @Override // defpackage.l1f
    public void onSuccess(T value) {
        this.b.onSuccess(value);
    }
}
