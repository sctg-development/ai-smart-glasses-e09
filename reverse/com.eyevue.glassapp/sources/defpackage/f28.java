package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
public final class f28 extends a78 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(f28.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    @dza
    public final gm6<Throwable, u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public f28(@dza gm6<? super Throwable, u1h> gm6Var) {
        this.e = gm6Var;
    }

    private final /* synthetic */ int get_invoked$volatile() {
        return this._invoked$volatile;
    }

    private final /* synthetic */ void set_invoked$volatile(int i) {
        this._invoked$volatile = i;
    }

    @Override // defpackage.a78
    public boolean getOnCancelling() {
        return true;
    }

    @Override // defpackage.a78
    public void invoke(@k1b Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
