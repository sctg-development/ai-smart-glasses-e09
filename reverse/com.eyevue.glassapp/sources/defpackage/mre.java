package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface mre {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final mre b = new sef();

        @dza
        public static final mre c = new tef();

        private a() {
        }

        public static /* synthetic */ mre WhileSubscribed$default(a aVar, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = 0;
            }
            if ((i & 2) != 0) {
                j2 = Long.MAX_VALUE;
            }
            return aVar.WhileSubscribed(j, j2);
        }

        @dza
        public final mre WhileSubscribed(long j, long j2) {
            return new uef(j, j2);
        }

        @dza
        public final mre getEagerly() {
            return b;
        }

        @dza
        public final mre getLazily() {
            return c;
        }
    }

    @dza
    iu5<kre> command(@dza eff<Integer> effVar);
}
