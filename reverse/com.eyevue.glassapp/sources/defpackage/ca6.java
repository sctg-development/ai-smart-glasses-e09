package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class ca6<T> extends vw5<T> {
    public final a56<T> b;
    public final AtomicBoolean c = new AtomicBoolean();

    public ca6(a56<T> source) {
        this.b = source;
    }

    public boolean b() {
        return !this.c.get() && this.c.compareAndSet(false, true);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe(s);
        this.c.set(true);
    }
}
