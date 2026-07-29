package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface kub {

    @ddf(parameters = 1)
    public static final class a implements kub {

        @dza
        public static final a a = new a();
        public static final int b = 0;

        private a() {
        }

        @Override // defpackage.kub
        public int calculateMainAxisPageSize(@dza cz3 cz3Var, int i, int i2) {
            return i;
        }
    }

    @ddf(parameters = 1)
    public static final class b implements kub {
        public static final int b = 0;
        public final float a;

        public /* synthetic */ b(float f, oo3 oo3Var) {
            this(f);
        }

        @Override // defpackage.kub
        public int calculateMainAxisPageSize(@dza cz3 cz3Var, int i, int i2) {
            return cz3Var.mo642roundToPx0680j_4(this.a);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return yf4.m5431equalsimpl0(this.a, ((b) obj).a);
            }
            return false;
        }

        /* JADX INFO: renamed from: getPageSize-D9Ej5fM, reason: not valid java name */
        public final float m2976getPageSizeD9Ej5fM() {
            return this.a;
        }

        public int hashCode() {
            return yf4.m5432hashCodeimpl(this.a);
        }

        private b(float f) {
            this.a = f;
        }
    }

    int calculateMainAxisPageSize(@dza cz3 cz3Var, int i, int i2);
}
