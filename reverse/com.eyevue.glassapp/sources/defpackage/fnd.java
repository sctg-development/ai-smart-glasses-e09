package defpackage;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class fnd<V> extends i4<V> {
    private fnd() {
    }

    public static <V> fnd<V> create() {
        return new fnd<>();
    }

    @Override // defpackage.i4
    public boolean set(@l1b V v) {
        return super.set(v);
    }

    @Override // defpackage.i4
    public boolean setException(Throwable th) {
        return super.setException(th);
    }

    @Override // defpackage.i4
    public boolean setFuture(lx8<? extends V> lx8Var) {
        return super.setFuture(lx8Var);
    }
}
