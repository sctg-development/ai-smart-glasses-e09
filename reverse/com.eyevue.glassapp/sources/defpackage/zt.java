package defpackage;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;

/* JADX INFO: loaded from: classes.dex */
public final class zt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence attachIndentationFixSpan(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        kaf.setSpan(spannableString, new ym7(), spannableString.length() - 1, spannableString.length() - 1);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int numberOfLinesThatFitMaxHeight(y4g y4gVar, int i) {
        int lineCount = y4gVar.getLineCount();
        for (int i2 = 0; i2 < lineCount; i2++) {
            if (y4gVar.getLineBottom(i2) > i) {
                return i2;
            }
        }
        return y4gVar.getLineCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldAttachIndentationFixSpan(s6g s6gVar, boolean z) {
        if (!z || d7g.m1253equalsimpl0(s6gVar.m4297getLetterSpacingXSAIIZE(), e7g.getSp(0)) || d7g.m1253equalsimpl0(s6gVar.m4297getLetterSpacingXSAIIZE(), d7g.b.m1267getUnspecifiedXSAIIZE())) {
            return false;
        }
        int iM4302getTextAligne0LSkKk = s6gVar.m4302getTextAligne0LSkKk();
        a1g.a aVar = a1g.b;
        return (a1g.m3equalsimpl0(iM4302getTextAligne0LSkKk, aVar.m13getUnspecifiede0LSkKk()) || a1g.m3equalsimpl0(s6gVar.m4302getTextAligne0LSkKk(), aVar.m12getStarte0LSkKk()) || a1g.m3equalsimpl0(s6gVar.m4302getTextAligne0LSkKk(), aVar.m9getJustifye0LSkKk())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutAlign-aXe7zB0, reason: not valid java name */
    public static final int m5676toLayoutAlignaXe7zB0(int i) {
        a1g.a aVar = a1g.b;
        if (a1g.m3equalsimpl0(i, aVar.m10getLefte0LSkKk())) {
            return 3;
        }
        if (a1g.m3equalsimpl0(i, aVar.m11getRighte0LSkKk())) {
            return 4;
        }
        if (a1g.m3equalsimpl0(i, aVar.m7getCentere0LSkKk())) {
            return 2;
        }
        return (!a1g.m3equalsimpl0(i, aVar.m12getStarte0LSkKk()) && a1g.m3equalsimpl0(i, aVar.m8getEnde0LSkKk())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutBreakStrategy-xImikfE, reason: not valid java name */
    public static final int m5677toLayoutBreakStrategyxImikfE(int i) {
        gt8.b.a aVar = gt8.b.b;
        if (gt8.b.m2035equalsimpl0(i, aVar.m2041getSimplefcGXIks())) {
            return 0;
        }
        if (gt8.b.m2035equalsimpl0(i, aVar.m2040getHighQualityfcGXIks())) {
            return 1;
        }
        return gt8.b.m2035equalsimpl0(i, aVar.m2039getBalancedfcGXIks()) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutHyphenationFrequency--3fSNIE, reason: not valid java name */
    public static final int m5678toLayoutHyphenationFrequency3fSNIE(int i) {
        gc7.a aVar = gc7.b;
        if (gc7.m1932equalsimpl0(i, aVar.m1936getAutovmbZdU8())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        gc7.m1932equalsimpl0(i, aVar.m1937getNonevmbZdU8());
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutLineBreakStyle-hpcqdu8, reason: not valid java name */
    public static final int m5679toLayoutLineBreakStylehpcqdu8(int i) {
        gt8.c.a aVar = gt8.c.b;
        if (gt8.c.m2046equalsimpl0(i, aVar.m2050getDefaultusljTpc())) {
            return 0;
        }
        if (gt8.c.m2046equalsimpl0(i, aVar.m2051getLooseusljTpc())) {
            return 1;
        }
        if (gt8.c.m2046equalsimpl0(i, aVar.m2052getNormalusljTpc())) {
            return 2;
        }
        return gt8.c.m2046equalsimpl0(i, aVar.m2053getStrictusljTpc()) ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutLineBreakWordStyle-wPN0Rpw, reason: not valid java name */
    public static final int m5680toLayoutLineBreakWordStylewPN0Rpw(int i) {
        gt8.d.a aVar = gt8.d.b;
        return (!gt8.d.m2058equalsimpl0(i, aVar.m2062getDefaultjp8hJ3c()) && gt8.d.m2058equalsimpl0(i, aVar.m2063getPhrasejp8hJ3c())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutTextGranularity-duNsdkg, reason: not valid java name */
    public static final int m5681toLayoutTextGranularityduNsdkg(int i) {
        d4g.a aVar = d4g.b;
        return (!d4g.m1235equalsimpl0(i, aVar.m1239getCharacterDRrd7Zo()) && d4g.m1235equalsimpl0(i, aVar.m1240getWordDRrd7Zo())) ? 1 : 0;
    }
}
