package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class zq5<T> implements m3b<T> {
    public final T a;

    public zq5(T t) {
        this.a = (T) bqc.checkNotNull(t, "object");
    }

    @Override // defpackage.m3b
    public T getObject() {
        return this.a;
    }

    @Override // defpackage.m3b
    public T returnObject(Object obj) {
        return null;
    }
}
