package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ik8<T> implements zzc<T> {
    public static final Object c = new Object();
    public volatile Object a;
    public volatile zzc<T> b;

    public ik8(T t) {
        this.a = c;
        this.a = t;
    }

    @mkh
    public boolean a() {
        return this.a != c;
    }

    @Override // defpackage.zzc
    public T get() {
        T t = (T) this.a;
        Object obj = c;
        if (t == obj) {
            synchronized (this) {
                try {
                    t = (T) this.a;
                    if (t == obj) {
                        t = this.b.get();
                        this.a = t;
                        this.b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return t;
    }

    public ik8(zzc<T> zzcVar) {
        this.a = c;
        this.b = zzcVar;
    }
}
