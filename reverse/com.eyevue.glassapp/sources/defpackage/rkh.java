package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public interface rkh {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final rkh b = new rkh() { // from class: qkh
            @Override // defpackage.rkh
            public final rng filter(iz izVar) {
                return rkh.a.None$lambda$0(izVar);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final rng None$lambda$0(iz izVar) {
            return new rng(izVar, pib.a.getIdentity());
        }

        @edf
        public static /* synthetic */ void getNone$annotations() {
        }

        @dza
        public final rkh getNone() {
            return b;
        }
    }

    @dza
    rng filter(@dza iz izVar);
}
