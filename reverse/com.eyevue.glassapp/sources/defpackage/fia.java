package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface fia extends y03.b {

    @dza
    public static final b K = b.a;

    public static final class a {
        public static <R> R fold(@dza fia fiaVar, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) y03.b.a.fold(fiaVar, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza fia fiaVar, @dza y03.c<E> cVar) {
            return (E) y03.b.a.get(fiaVar, cVar);
        }

        @dza
        @Deprecated
        public static y03.c<?> getKey(@dza fia fiaVar) {
            return fia.super.getKey();
        }

        @dza
        public static y03 minusKey(@dza fia fiaVar, @dza y03.c<?> cVar) {
            return y03.b.a.minusKey(fiaVar, cVar);
        }

        @dza
        public static y03 plus(@dza fia fiaVar, @dza y03 y03Var) {
            return y03.b.a.plus(fiaVar, y03Var);
        }
    }

    public static final class b implements y03.c<fia> {
        public static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    @Override // y03.b
    @dza
    default y03.c<?> getKey() {
        return K;
    }

    @k1b
    <R> Object withFrameNanos(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var);
}
