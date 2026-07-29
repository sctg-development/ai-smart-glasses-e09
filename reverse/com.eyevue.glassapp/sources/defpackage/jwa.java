package defpackage;

import android.text.Spannable;
import android.text.SpannableString;

/* JADX INFO: loaded from: classes6.dex */
public class jwa extends Spannable.Factory {

    public static class a {
        public static final jwa a = new jwa();
    }

    @kya
    public static jwa getInstance() {
        return a.a;
    }

    @Override // android.text.Spannable.Factory
    public Spannable newSpannable(CharSequence charSequence) {
        return charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
    }
}
