package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f3e {

    @dza
    public static final uzc<d3e> a = vn2.staticCompositionLocalOf(a.a);

    public static final class a extends ah8 implements dm6<d3e> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final d3e invoke() {
            return null;
        }
    }

    @dza
    public static final d3e SaveableStateRegistry(@k1b Map<String, ? extends List<? extends Object>> map, @dza gm6<Object, Boolean> gm6Var) {
        return new e3e(map, gm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fastIsBlank(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!pu1.isWhitespace(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @dza
    public static final uzc<d3e> getLocalSaveableStateRegistry() {
        return a;
    }
}
