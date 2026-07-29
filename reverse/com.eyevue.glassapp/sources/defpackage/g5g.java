package defpackage;

import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class g5g {
    public final WeakReference<Layout> a;

    public g5g(@kya Layout layout) {
        this.a = new WeakReference<>(layout);
    }

    public static void applyTo(@kya Spannable spannable, @kya Layout layout) {
        g5g[] g5gVarArr = (g5g[]) spannable.getSpans(0, spannable.length(), g5g.class);
        if (g5gVarArr != null) {
            for (g5g g5gVar : g5gVarArr) {
                spannable.removeSpan(g5gVar);
            }
        }
        spannable.setSpan(new g5g(layout), 0, spannable.length(), 18);
    }

    @l1b
    public static Layout layoutOf(@kya CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return layoutOf((Spanned) charSequence);
        }
        return null;
    }

    @l1b
    public Layout layout() {
        return this.a.get();
    }

    @l1b
    public static Layout layoutOf(@kya Spanned spanned) {
        g5g[] g5gVarArr = (g5g[]) spanned.getSpans(0, spanned.length(), g5g.class);
        if (g5gVarArr == null || g5gVarArr.length <= 0) {
            return null;
        }
        return g5gVarArr[0].layout();
    }
}
