package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class ya0 {

    @dza
    public final AtomicBoolean a;

    public ya0(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public final boolean get() {
        return this.a.get();
    }

    public final void set(boolean z) {
        this.a.set(z);
    }
}
