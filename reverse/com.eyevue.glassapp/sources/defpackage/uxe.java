package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uxe<T> implements c0d<T> {
    public static final Object c = new Object();
    public static final /* synthetic */ boolean d = false;
    public volatile c0d<T> a;
    public volatile Object b = c;

    private uxe(c0d<T> c0dVar) {
        this.a = c0dVar;
    }

    public static <P extends c0d<T>, T> c0d<T> provider(P p) {
        return ((p instanceof uxe) || (p instanceof hd4)) ? p : new uxe((c0d) ypc.checkNotNull(p));
    }

    @Override // defpackage.c0d
    public T get() {
        T t = (T) this.b;
        if (t != c) {
            return t;
        }
        c0d<T> c0dVar = this.a;
        if (c0dVar == null) {
            return (T) this.b;
        }
        T t2 = c0dVar.get();
        this.b = t2;
        this.a = null;
        return t2;
    }
}
