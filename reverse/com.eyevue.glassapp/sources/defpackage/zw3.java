package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zw3<T> implements ld5<T> {
    public c0d<T> a;

    public static <T> void setDelegate(c0d<T> c0dVar, c0d<T> c0dVar2) {
        ypc.checkNotNull(c0dVar2);
        zw3 zw3Var = (zw3) c0dVar;
        if (zw3Var.a != null) {
            throw new IllegalStateException();
        }
        zw3Var.a = c0dVar2;
    }

    public c0d<T> a() {
        return (c0d) ypc.checkNotNull(this.a);
    }

    @Override // defpackage.c0d
    public T get() {
        c0d<T> c0dVar = this.a;
        if (c0dVar != null) {
            return c0dVar.get();
        }
        throw new IllegalStateException();
    }

    @Deprecated
    public void setDelegatedProvider(c0d<T> c0dVar) {
        setDelegate(this, c0dVar);
    }
}
