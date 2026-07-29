package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface pib {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final pib b = new C0596a();

        /* JADX INFO: renamed from: pib$a$a, reason: collision with other inner class name */
        public static final class C0596a implements pib {
            @Override // defpackage.pib
            public int originalToTransformed(int i) {
                return i;
            }

            @Override // defpackage.pib
            public int transformedToOriginal(int i) {
                return i;
            }
        }

        private a() {
        }

        @dza
        public final pib getIdentity() {
            return b;
        }
    }

    int originalToTransformed(int i);

    int transformedToOriginal(int i);
}
