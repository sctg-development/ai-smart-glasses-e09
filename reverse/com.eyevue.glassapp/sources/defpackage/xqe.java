package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class xqe {

    @Deprecated
    public static final class a {
        public static a b;
        public final C0779a a = new C0779a();

        /* JADX INFO: renamed from: xqe$a$a, reason: collision with other inner class name */
        public static class C0779a {
            public void apply(@kya SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        private a() {
        }

        @Deprecated
        public static a getInstance() {
            if (b == null) {
                b = new a();
            }
            return b;
        }

        @Deprecated
        public void apply(@kya SharedPreferences.Editor editor) {
            this.a.apply(editor);
        }
    }

    private xqe() {
    }
}
