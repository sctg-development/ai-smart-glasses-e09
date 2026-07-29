package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface vh9 {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int fractionOfContainer$lambda$0(float f, cz3 cz3Var, int i, int i2) {
            return fq9.roundToInt(f * i2);
        }

        @dza
        public final vh9 fractionOfContainer(final float f) {
            return new vh9() { // from class: uh9
                @Override // defpackage.vh9
                public final int calculateSpacing(cz3 cz3Var, int i, int i2) {
                    return vh9.a.fractionOfContainer$lambda$0(f, cz3Var, i, i2);
                }
            };
        }
    }

    int calculateSpacing(@dza cz3 cz3Var, int i, int i2);
}
