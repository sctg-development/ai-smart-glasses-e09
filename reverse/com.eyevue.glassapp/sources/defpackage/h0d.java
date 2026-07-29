package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class h0d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements a0d<T> {
        public final /* synthetic */ b0d a;

        public a(b0d b0dVar) {
            this.a = b0dVar;
        }

        @Override // defpackage.b0d
        public T get() {
            return (T) this.a.get();
        }
    }

    private h0d() {
    }

    public static <T> a0d<T> asDaggerProvider(b0d<T> b0dVar) {
        eqc.checkNotNull(b0dVar);
        return new a(b0dVar);
    }
}
