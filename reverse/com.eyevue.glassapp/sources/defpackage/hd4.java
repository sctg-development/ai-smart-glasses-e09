package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hd4<T> implements c0d<T>, lk8<T> {
    public static final Object c = new Object();
    public static final /* synthetic */ boolean d = false;
    public volatile c0d<T> a;
    public volatile Object b = c;

    private hd4(c0d<T> c0dVar) {
        this.a = c0dVar;
    }

    public static <P extends c0d<T>, T> lk8<T> lazy(P p) {
        return p instanceof lk8 ? (lk8) p : new hd4((c0d) ypc.checkNotNull(p));
    }

    public static <P extends c0d<T>, T> c0d<T> provider(P p) {
        ypc.checkNotNull(p);
        return p instanceof hd4 ? p : new hd4(p);
    }

    private static Object reentrantCheck(Object obj, Object obj2) {
        if (obj == c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // defpackage.c0d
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
}
