package defpackage;

import android.view.inputmethod.EditorInfo;

/* JADX INFO: loaded from: classes.dex */
public final class ap4 {
    private static final boolean hasFlag(int i, int i2) {
        return (i & i2) == i2;
    }

    /* JADX INFO: renamed from: update-pLxbY9I, reason: not valid java name */
    public static final void m747updatepLxbY9I(@dza EditorInfo editorInfo, @dza CharSequence charSequence, long j, @dza tj7 tj7Var, @k1b String[] strArr) {
        String privateImeOptions;
        int iM4503getImeActioneUduSuo = tj7Var.m4503getImeActioneUduSuo();
        sj7.a aVar = sj7.b;
        int i = 3;
        int i2 = 6;
        if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4358getDefaulteUduSuo())) {
            if (!tj7Var.getSingleLine()) {
                i2 = 0;
            }
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4362getNoneeUduSuo())) {
            i2 = 1;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4360getGoeUduSuo())) {
            i2 = 2;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4361getNexteUduSuo())) {
            i2 = 5;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4363getPreviouseUduSuo())) {
            i2 = 7;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4364getSearcheUduSuo())) {
            i2 = 3;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4365getSendeUduSuo())) {
            i2 = 4;
        } else if (!sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4359getDoneeUduSuo())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i2;
        zfc platformImeOptions = tj7Var.getPlatformImeOptions();
        if (platformImeOptions != null && (privateImeOptions = platformImeOptions.getPrivateImeOptions()) != null) {
            editorInfo.privateImeOptions = privateImeOptions;
        }
        v19.a.setHintLocales(editorInfo, tj7Var.getHintLocales());
        int iM4504getKeyboardTypePjHm6EE = tj7Var.m4504getKeyboardTypePjHm6EE();
        ff8.a aVar2 = ff8.b;
        if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1816getTextPjHm6EE())) {
            i = 1;
        } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1809getAsciiPjHm6EE())) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i = 1;
        } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1812getNumberPjHm6EE())) {
            i = 2;
        } else if (!ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1815getPhonePjHm6EE())) {
            if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1818getUriPjHm6EE())) {
                i = 17;
            } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1811getEmailPjHm6EE())) {
                i = 33;
            } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1814getPasswordPjHm6EE())) {
                i = 129;
            } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1813getNumberPasswordPjHm6EE())) {
                i = 18;
            } else {
                if (!ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1810getDecimalPjHm6EE())) {
                    throw new IllegalStateException("Invalid Keyboard Type");
                }
                i = 8194;
            }
        }
        editorInfo.inputType = i;
        if (!tj7Var.getSingleLine() && hasFlag(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (sj7.m4345equalsimpl0(tj7Var.m4503getImeActioneUduSuo(), aVar.m4358getDefaulteUduSuo())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (hasFlag(editorInfo.inputType, 1)) {
            int iM4502getCapitalizationIUNYP9k = tj7Var.m4502getCapitalizationIUNYP9k();
            df8.a aVar3 = df8.b;
            if (df8.m1307equalsimpl0(iM4502getCapitalizationIUNYP9k, aVar3.m1316getCharactersIUNYP9k())) {
                editorInfo.inputType |= 4096;
            } else if (df8.m1307equalsimpl0(iM4502getCapitalizationIUNYP9k, aVar3.m1320getWordsIUNYP9k())) {
                editorInfo.inputType |= 8192;
            } else if (df8.m1307equalsimpl0(iM4502getCapitalizationIUNYP9k, aVar3.m1318getSentencesIUNYP9k())) {
                editorInfo.inputType |= 16384;
            }
            if (tj7Var.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = e6g.m1553getStartimpl(j);
        editorInfo.initialSelEnd = e6g.m1548getEndimpl(j);
        zo4.setInitialSurroundingText(editorInfo, charSequence);
        if (strArr != null) {
            zo4.setContentMimeTypes(editorInfo, strArr);
        }
        editorInfo.imeOptions |= 33554432;
        if (!unf.isStylusHandwritingSupported() || ff8.m1795equalsimpl0(tj7Var.m4504getKeyboardTypePjHm6EE(), aVar2.m1814getPasswordPjHm6EE()) || ff8.m1795equalsimpl0(tj7Var.m4504getKeyboardTypePjHm6EE(), aVar2.m1813getNumberPasswordPjHm6EE())) {
            zo4.setStylusHandwritingEnabled(editorInfo, false);
        } else {
            zo4.setStylusHandwritingEnabled(editorInfo, true);
            yo4.a.setHandwritingGestures(editorInfo);
        }
    }

    /* JADX INFO: renamed from: update-pLxbY9I$default, reason: not valid java name */
    public static /* synthetic */ void m748updatepLxbY9I$default(EditorInfo editorInfo, CharSequence charSequence, long j, tj7 tj7Var, String[] strArr, int i, Object obj) {
        if ((i & 8) != 0) {
            strArr = null;
        }
        m747updatepLxbY9I(editorInfo, charSequence, j, tj7Var, strArr);
    }
}
