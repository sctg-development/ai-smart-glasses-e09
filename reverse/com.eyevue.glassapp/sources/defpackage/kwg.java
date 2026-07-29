package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface kwg extends bff<Object> {

    @ddf(parameters = 1)
    public static final class a implements kwg, bff<Object> {
        public static final int b = 0;

        @dza
        public final p90 a;

        public a(@dza p90 p90Var) {
            this.a = p90Var;
        }

        @Override // defpackage.kwg
        public boolean getCacheable() {
            return this.a.getCacheable$ui_text_release();
        }

        @dza
        public final p90 getCurrent$ui_text_release() {
            return this.a;
        }

        @Override // defpackage.bff
        @dza
        public Object getValue() {
            return this.a.getValue();
        }
    }

    boolean getCacheable();

    @ddf(parameters = 1)
    public static final class b implements kwg {
        public static final int c = 0;

        @dza
        public final Object a;
        public final boolean b;

        public b(@dza Object obj, boolean z) {
            this.a = obj;
            this.b = z;
        }

        @Override // defpackage.kwg
        public boolean getCacheable() {
            return this.b;
        }

        @Override // defpackage.bff
        @dza
        public Object getValue() {
            return this.a;
        }

        public /* synthetic */ b(Object obj, boolean z, int i, oo3 oo3Var) {
            this(obj, (i & 2) != 0 ? true : z);
        }
    }
}
