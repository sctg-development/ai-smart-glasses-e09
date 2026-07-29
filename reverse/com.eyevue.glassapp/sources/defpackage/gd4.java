package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class gd4<T> implements a0d<T>, jk8<T> {
    public static final Object c = new Object();
    public static final /* synthetic */ boolean d = false;
    public volatile a0d<T> a;
    public volatile Object b = c;

    private gd4(a0d<T> a0dVar) {
        this.a = a0dVar;
    }

    public static <P extends a0d<T>, T> jk8<T> lazy(P p) {
        return p instanceof jk8 ? (jk8) p : new gd4((a0d) eqc.checkNotNull(p));
    }

    public static <P extends a0d<T>, T> a0d<T> provider(P p) {
        eqc.checkNotNull(p);
        return p instanceof gd4 ? p : new gd4(p);
    }

    private static Object reentrantCheck(Object obj, Object obj2) {
        if (obj == c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // defpackage.b0d
    public T get() {
        T t = (T) this.b;
        Object obj = c;
        if (t == obj) {
            synchronized (this) {
                try {
                    t = (T) this.b;
                    if (t == obj) {
                        t = this.a.get();
                        this.b = reentrantCheck(this.b, t);
                        this.a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return t;
    }

    public static <P extends b0d<T>, T> jk8<T> lazy(P p) {
        return lazy(h0d.asDaggerProvider(p));
    }

    @Deprecated
    public static <P extends b0d<T>, T> b0d<T> provider(P p) {
        return provider(h0d.asDaggerProvider(p));
    }
}
