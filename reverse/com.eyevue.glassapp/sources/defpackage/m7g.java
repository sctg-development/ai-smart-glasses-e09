package defpackage;

import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class m7g {
    public final WeakReference<TextView> a;

    public m7g(@kya TextView textView) {
        this.a = new WeakReference<>(textView);
    }

    public static void applyTo(@kya Spannable spannable, @kya TextView textView) {
        m7g[] m7gVarArr = (m7g[]) spannable.getSpans(0, spannable.length(), m7g.class);
        if (m7gVarArr != null) {
            for (m7g m7gVar : m7gVarArr) {
                spannable.removeSpan(m7gVar);
            }
        }
        spannable.setSpan(new m7g(textView), 0, spannable.length(), 18);
    }

    @l1b
    public static TextView textViewOf(@kya CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return textViewOf((Spanned) charSequence);
        }
        return null;
    }

    @l1b
    public TextView textView() {
        return this.a.get();
    }

    @l1b
    public static TextView textViewOf(@kya Spanned spanned) {
        m7g[] m7gVarArr = (m7g[]) spanned.getSpans(0, spanned.length(), m7g.class);
        if (m7gVarArr == null || m7gVarArr.length <= 0) {
            return null;
        }
        return m7gVarArr[0].textView();
    }
}
