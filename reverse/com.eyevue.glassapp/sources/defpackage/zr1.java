package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface zr1<E> extends pfe<E>, bad<E> {

    @dza
    public static final b h = b.a;
    public static final int i = Integer.MAX_VALUE;
    public static final int j = 0;
    public static final int k = -1;
    public static final int l = -2;
    public static final int n = -3;

    @dza
    public static final String o = "kotlinx.coroutines.channels.defaultBuffer";

    public static final class a {
        @dza
        public static <E> ice<E> getOnReceiveOrNull(@dza zr1<E> zr1Var) {
            return bad.a.getOnReceiveOrNull(zr1Var);
        }

        @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean offer(@dza zr1<E> zr1Var, E e) {
            return pfe.a.offer(zr1Var, e);
        }

        @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @bkd(expression = "tryReceive().getOrNull()", imports = {}))
        @k1b
        public static <E> E poll(@dza zr1<E> zr1Var) {
            return (E) bad.a.poll(zr1Var);
        }

        @qz3(level = uz3.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @bkd(expression = "receiveCatching().getOrNull()", imports = {}))
        @zb9
        @k1b
        public static <E> Object receiveOrNull(@dza zr1<E> zr1Var, @dza uy2<? super E> uy2Var) {
            return bad.a.receiveOrNull(zr1Var, uy2Var);
        }
    }

    public static final class b {
        public static final int b = Integer.MAX_VALUE;
        public static final int c = 0;
        public static final int d = -1;
        public static final int e = -2;
        public static final int f = -3;

        @dza
        public static final String g = "kotlinx.coroutines.channels.defaultBuffer";
        public static final /* synthetic */ b a = new b();
        public static final int h = avf.systemProp("kotlinx.coroutines.channels.defaultBuffer", 64, 1, o31.N);

        private b() {
        }

        public final int getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core() {
            return h;
        }
    }
}
