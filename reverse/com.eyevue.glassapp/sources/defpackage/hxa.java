package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class hxa<R> implements jog<R> {
    public static final hxa<?> a = new hxa<>();
    public static final nog<?> b = new a();

    public static class a<R> implements nog<R> {
        @Override // defpackage.nog
        public jog<R> build(ig3 ig3Var, boolean z) {
            return hxa.a;
        }
    }

    public static <R> jog<R> get() {
        return a;
    }

    public static <R> nog<R> getFactory() {
        return (nog<R>) b;
    }

    @Override // defpackage.jog
    public boolean transition(Object obj, jog.a aVar) {
        return false;
    }
}
