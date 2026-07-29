package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rod<T> implements u76<T>, o84 {
    public final AtomicReference<vof> a = new AtomicReference<>();
    public final uv8 b = new uv8();
    public final AtomicLong c = new AtomicLong();

    public void a() {
        b(Long.MAX_VALUE);
    }

    public final void add(o84 resource) {
        Objects.requireNonNull(resource, "resource is null");
        this.b.add(resource);
    }

    public final void b(long n) {
        bpf.deferredRequest(this.a, this.c, n);
    }

    @Override // defpackage.o84
    public final void dispose() {
        if (bpf.cancel(this.a)) {
            this.b.dispose();
        }
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        return this.a.get() == bpf.CANCELLED;
    }

    @Override // defpackage.u76, defpackage.oof
    public final void onSubscribe(vof s) {
        if (qt4.setOnce(this.a, s, getClass())) {
            long andSet = this.c.getAndSet(0L);
            if (andSet != 0) {
                s.request(andSet);
            }
            a();
        }
    }
}
