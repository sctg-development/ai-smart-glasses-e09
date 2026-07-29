package defpackage;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.emoji2.text.c;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class t4g {

    @dza
    public static final String a = "TextInputServiceAndroid";

    @dza
    public static final Executor asExecutor(@dza final Choreographer choreographer) {
        return new Executor() { // from class: s4g
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                t4g.asExecutor$lambda$2(choreographer, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void asExecutor$lambda$2(Choreographer choreographer, final Runnable runnable) {
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: r4g
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                runnable.run();
            }
        });
    }

    private static final boolean hasFlag(int i, int i2) {
        return (i & i2) == i2;
    }

    public static final void update(@dza EditorInfo editorInfo, @dza tj7 tj7Var, @dza v3g v3gVar) {
        String privateImeOptions;
        int iM4503getImeActioneUduSuo = tj7Var.m4503getImeActioneUduSuo();
        sj7.a aVar = sj7.b;
        int i = 6;
        if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4358getDefaulteUduSuo())) {
            if (!tj7Var.getSingleLine()) {
                i = 0;
            }
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4362getNoneeUduSuo())) {
            i = 1;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4360getGoeUduSuo())) {
            i = 2;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4361getNexteUduSuo())) {
            i = 5;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4363getPreviouseUduSuo())) {
            i = 7;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4364getSearcheUduSuo())) {
            i = 3;
        } else if (sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4365getSendeUduSuo())) {
            i = 4;
        } else if (!sj7.m4345equalsimpl0(iM4503getImeActioneUduSuo, aVar.m4359getDoneeUduSuo())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i;
        zfc platformImeOptions = tj7Var.getPlatformImeOptions();
        if (platformImeOptions != null && (privateImeOptions = platformImeOptions.getPrivateImeOptions()) != null) {
            editorInfo.privateImeOptions = privateImeOptions;
        }
        int iM4504getKeyboardTypePjHm6EE = tj7Var.m4504getKeyboardTypePjHm6EE();
        ff8.a aVar2 = ff8.b;
        if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1816getTextPjHm6EE())) {
            editorInfo.inputType = 1;
        } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1809getAsciiPjHm6EE())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1812getNumberPjHm6EE())) {
            editorInfo.inputType = 2;
        } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1815getPhonePjHm6EE())) {
            editorInfo.inputType = 3;
        } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1818getUriPjHm6EE())) {
            editorInfo.inputType = 17;
        } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1811getEmailPjHm6EE())) {
            editorInfo.inputType = 33;
        } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1814getPasswordPjHm6EE())) {
            editorInfo.inputType = 129;
        } else if (ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1813getNumberPasswordPjHm6EE())) {
            editorInfo.inputType = 18;
        } else {
            if (!ff8.m1795equalsimpl0(iM4504getKeyboardTypePjHm6EE, aVar2.m1810getDecimalPjHm6EE())) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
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
        editorInfo.initialSelStart = e6g.m1553getStartimpl(v3gVar.m4833getSelectiond9O1mEE());
        editorInfo.initialSelEnd = e6g.m1548getEndimpl(v3gVar.m4833getSelectiond9O1mEE());
        zo4.setInitialSurroundingText(editorInfo, v3gVar.getText());
        editorInfo.imeOptions |= 33554432;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWithEmojiCompat(EditorInfo editorInfo) {
        if (c.isConfigured()) {
            c.get().updateEditorInfo(editorInfo);
        }
    }
}
