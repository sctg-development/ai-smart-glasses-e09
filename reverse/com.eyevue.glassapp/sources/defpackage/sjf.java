package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class sjf<T> extends AtomicInteger implements u76<T>, vof {
    private static final long serialVersionUID = -4945028590049415624L;
    public final oof<? super T> a;
    public final mb0 b = new mb0();
    public final AtomicLong c = new AtomicLong();
    public final AtomicReference<vof> d = new AtomicReference<>();
    public final AtomicBoolean e = new AtomicBoolean();
    public volatile boolean f;

    public sjf(oof<? super T> downstream) {
        this.a = downstream;
    }

    @Override // defpackage.vof
    public void cancel() {
        if (this.f) {
            return;
        }
        bpf.cancel(this.d);
    }

    @Override // defpackage.oof
    public void onComplete() {
        this.f = true;
        q17.onComplete(this.a, this, this.b);
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        this.f = true;
        q17.onError(this.a, t, this, this.b);
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        q17.onNext(this.a, t, this, this.b);
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        if (this.e.compareAndSet(false, true)) {
            this.a.onSubscribe(this);
            bpf.deferredSetOnce(this.d, this.c, s);
        } else {
            s.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // defpackage.vof
    public void request(long n) {
        if (n > 0) {
            bpf.deferredRequest(this.d, this.c, n);
            return;
        }
        cancel();
        onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + n));
    }
}
