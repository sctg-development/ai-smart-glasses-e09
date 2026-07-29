package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ngc {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final ngc b = new C0561a();

        /* JADX INFO: renamed from: ngc$a$a, reason: collision with other inner class name */
        public static final class C0561a implements ngc {
        }

        private a() {
        }

        @dza
        public final ngc getDefault$ui_text_release() {
            return b;
        }
    }

    @k1b
    default lc6 interceptFontFamily(@k1b lc6 lc6Var) {
        return lc6Var;
    }

    /* JADX INFO: renamed from: interceptFontStyle-T2F_aPo, reason: not valid java name */
    default int m3416interceptFontStyleT2F_aPo(int i) {
        return i;
    }

    /* JADX INFO: renamed from: interceptFontSynthesis-Mscr08Y, reason: not valid java name */
    default int m3417interceptFontSynthesisMscr08Y(int i) {
        return i;
    }

    @dza
    default rd6 interceptFontWeight(@dza rd6 rd6Var) {
        return rd6Var;
    }
}
