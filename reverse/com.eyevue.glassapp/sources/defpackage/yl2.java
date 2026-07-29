package defpackage;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class yl2 {

    @dza
    public static gm6<? super View, ? extends rl2> a = a.a;

    public static final class a extends ah8 implements gm6<View, rl2> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final rl2 invoke(@dza View view) {
            return Build.VERSION.SDK_INT >= 34 ? new xl2(view) : new ul2(view);
        }
    }

    @dza
    public static final rl2 ComposeInputMethodManager(@dza View view) {
        return a.invoke(view);
    }

    @c0g
    @dza
    @mkh
    public static final gm6<View, rl2> overrideComposeInputMethodManagerFactoryForTests(@dza gm6<? super View, ? extends rl2> gm6Var) {
        gm6 gm6Var2 = a;
        a = gm6Var;
        return gm6Var2;
    }
}
