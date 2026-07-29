package defpackage;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.emoji2.text.c;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vt {

    @dza
    public static final a a = new a();

    public static final class a extends CharacterStyle {
        @Override // android.text.style.CharacterStyle
        public void updateDrawState(@k1b TextPaint textPaint) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [androidx.emoji2.text.c] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @dza
    public static final CharSequence createCharSequence(@dza String str, float f, @dza s6g s6gVar, @dza List<iz.c<eaf>> list, @dza List<iz.c<efc>> list2, @dza cz3 cz3Var, @dza en6<? super lc6, ? super rd6, ? super nd6, ? super od6, ? extends Typeface> en6Var, boolean z) {
        CharSequence charSequenceProcess;
        kgc paragraphStyle;
        if (z && c.isConfigured()) {
            xgc platformStyle = s6gVar.getPlatformStyle();
            zq4 zq4VarM5659boximpl = (platformStyle == null || (paragraphStyle = platformStyle.getParagraphStyle()) == null) ? null : zq4.m5659boximpl(paragraphStyle.m2887getEmojiSupportMatch_3YsG6Y());
            charSequenceProcess = c.get().process(str, 0, str.length(), Integer.MAX_VALUE, zq4VarM5659boximpl == null ? 0 : zq4.m5662equalsimpl0(zq4VarM5659boximpl.m5665unboximpl(), zq4.b.m5666getAll_3YsG6Y()));
            t08.checkNotNull(charSequenceProcess);
        } else {
            charSequenceProcess = str;
        }
        if (list.isEmpty() && list2.isEmpty() && t08.areEqual(s6gVar.getTextIndent(), j4g.c.getNone()) && e7g.m1565isUnspecifiedR2X_6o(s6gVar.m4300getLineHeightXSAIIZE())) {
            return charSequenceProcess;
        }
        Spannable spannableString = charSequenceProcess instanceof Spannable ? (Spannable) charSequenceProcess : new SpannableString(charSequenceProcess);
        if (t08.areEqual(s6gVar.getTextDecoration(), o1g.b.getUnderline())) {
            kaf.setSpan(spannableString, a, 0, str.length());
        }
        if (isIncludeFontPaddingEnabled(s6gVar) && s6gVar.getLineHeightStyle() == null) {
            kaf.m2568setLineHeightr9BaKPg(spannableString, s6gVar.m4300getLineHeightXSAIIZE(), f, cz3Var);
        } else {
            kt8 lineHeightStyle = s6gVar.getLineHeightStyle();
            if (lineHeightStyle == null) {
                lineHeightStyle = kt8.c.getDefault();
            }
            kaf.m2567setLineHeightKmRG4DE(spannableString, s6gVar.m4300getLineHeightXSAIIZE(), f, cz3Var, lineHeightStyle);
        }
        kaf.setTextIndent(spannableString, s6gVar.getTextIndent(), f, cz3Var);
        kaf.setSpanStyles(spannableString, s6gVar, list, cz3Var, en6Var);
        hfc.setPlaceholders(spannableString, list2, cz3Var);
        return spannableString;
    }

    public static final boolean isIncludeFontPaddingEnabled(@dza s6g s6gVar) {
        kgc paragraphStyle;
        xgc platformStyle = s6gVar.getPlatformStyle();
        if (platformStyle == null || (paragraphStyle = platformStyle.getParagraphStyle()) == null) {
            return false;
        }
        return paragraphStyle.getIncludeFontPadding();
    }
}
