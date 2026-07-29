package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
public class xi2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(xi2.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    @dza
    @cb8
    public final Throwable a;

    public xi2(@dza Throwable th, boolean z) {
        this.a = th;
        this._handled$volatile = z ? 1 : 0;
    }

    private final /* synthetic */ int get_handled$volatile() {
        return this._handled$volatile;
    }

    private final /* synthetic */ void set_handled$volatile(int i) {
        this._handled$volatile = i;
    }

    public final boolean getHandled() {
        return b.get(this) != 0;
    }

    public final boolean makeHandled() {
        return b.compareAndSet(this, 0, 1);
    }

    @dza
    public String toString() {
        return aj3.getClassSimpleName(this) + g2.k + this.a + g2.l;
    }

    public /* synthetic */ xi2(Throwable th, boolean z, int i, oo3 oo3Var) {
        this(th, (i & 2) != 0 ? false : z);
    }
}
