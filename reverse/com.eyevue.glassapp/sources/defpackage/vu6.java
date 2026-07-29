package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class vu6 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements b<T> {
        public volatile T a;
        public final /* synthetic */ b b;

        public a(b bVar) {
            this.b = bVar;
        }

        @Override // vu6.b
        public T get() {
            if (this.a == null) {
                synchronized (this) {
                    try {
                        if (this.a == null) {
                            this.a = (T) zpc.checkNotNull(this.b.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.a;
        }
    }

    public interface b<T> {
        T get();
    }

    private vu6() {
    }

    public static <T> b<T> memorize(b<T> bVar) {
        return new a(bVar);
    }
}
