package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ere<T> implements m3b<T> {
    public final dre.d<T> a;

    private ere(dre.d<T> dVar) {
        this.a = dVar;
    }

    public static <T> ere<T> forResource(dre.d<T> dVar) {
        return new ere<>(dVar);
    }

    @Override // defpackage.m3b
    public T getObject() {
        return (T) dre.get(this.a);
    }

    @Override // defpackage.m3b
    public T returnObject(Object obj) {
        dre.release(this.a, obj);
        return null;
    }
}
