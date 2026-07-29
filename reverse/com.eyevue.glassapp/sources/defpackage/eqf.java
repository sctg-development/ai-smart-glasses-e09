package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class eqf {
    private eqf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$removeAllEmbeddedStyling$0(Object obj) {
        return !(obj instanceof kh8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$removeEmbeddedFontSizes$1(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static void removeAllEmbeddedStyling(d93.c cVar) {
        cVar.clearWindowColor();
        if (cVar.getText() instanceof Spanned) {
            if (!(cVar.getText() instanceof Spannable)) {
                cVar.setText(SpannableString.valueOf(cVar.getText()));
            }
            removeSpansIf((Spannable) r80.checkNotNull(cVar.getText()), new rqc() { // from class: cqf
                @Override // defpackage.rqc
                public final boolean apply(Object obj) {
                    return eqf.lambda$removeAllEmbeddedStyling$0(obj);
                }
            });
        }
        removeEmbeddedFontSizes(cVar);
    }

    public static void removeEmbeddedFontSizes(d93.c cVar) {
        cVar.setTextSize(-3.4028235E38f, Integer.MIN_VALUE);
        if (cVar.getText() instanceof Spanned) {
            if (!(cVar.getText() instanceof Spannable)) {
                cVar.setText(SpannableString.valueOf(cVar.getText()));
            }
            removeSpansIf((Spannable) r80.checkNotNull(cVar.getText()), new rqc() { // from class: dqf
                @Override // defpackage.rqc
                public final boolean apply(Object obj) {
                    return eqf.lambda$removeEmbeddedFontSizes$1(obj);
                }
            });
        }
    }

    private static void removeSpansIf(Spannable spannable, rqc<Object> rqcVar) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (rqcVar.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static float resolveTextSize(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else {
            if (i != 1) {
                if (i != 2) {
                    return -3.4028235E38f;
                }
                return f;
            }
            f2 = i2;
        }
        return f * f2;
    }
}
