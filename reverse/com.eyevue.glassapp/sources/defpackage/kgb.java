package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class kgb<T> extends c4b<T> {
    public final fof<T> a;
    public final AtomicBoolean b = new AtomicBoolean();

    public kgb(fof<T> source) {
        this.a = source;
    }

    public boolean a() {
        return !this.b.get() && this.b.compareAndSet(false, true);
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> s) {
        this.a.subscribe(s);
        this.b.set(true);
    }
}
