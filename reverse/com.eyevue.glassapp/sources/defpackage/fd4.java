package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class fd4<T> implements b0d<T>, hk8<T> {
    public static final Object c = new Object();
    public static final /* synthetic */ boolean d = false;
    public volatile b0d<T> a;
    public volatile Object b = c;

    private fd4(b0d<T> b0dVar) {
        this.a = b0dVar;
    }

    public static <P extends b0d<T>, T> hk8<T> lazy(P p) {
        return p instanceof hk8 ? (hk8) p : new fd4((b0d) aqc.checkNotNull(p));
    }

    public static <P extends b0d<T>, T> b0d<T> provider(P p) {
        aqc.checkNotNull(p);
        return p instanceof fd4 ? p : new fd4(p);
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
}
