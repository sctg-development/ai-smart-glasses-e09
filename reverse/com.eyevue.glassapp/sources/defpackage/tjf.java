package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class tjf<T> extends AtomicInteger implements v76<T>, vof {
    private static final long serialVersionUID = -4945028590049415624L;
    public final oof<? super T> a;
    public final nb0 b = new nb0();
    public final AtomicLong c = new AtomicLong();
    public final AtomicReference<vof> d = new AtomicReference<>();
    public final AtomicBoolean e = new AtomicBoolean();
    public volatile boolean f;

    public tjf(oof<? super T> oofVar) {
        this.a = oofVar;
    }

    @Override // defpackage.vof
    public void cancel() {
        if (this.f) {
            return;
        }
        cpf.cancel(this.d);
    }

    @Override // defpackage.oof
    public void onComplete() {
        this.f = true;
        r17.onComplete(this.a, this, this.b);
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        this.f = true;
        r17.onError(this.a, th, this, this.b);
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        r17.onNext(this.a, t, this, this.b);
    }

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (this.e.compareAndSet(false, true)) {
            this.a.onSubscribe(this);
            cpf.deferredSetOnce(this.d, this.c, vofVar);
        } else {
            vofVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // defpackage.vof
    public void request(long j) {
        if (j > 0) {
            cpf.deferredRequest(this.d, this.c, j);
            return;
        }
        cancel();
        onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j));
    }
}
