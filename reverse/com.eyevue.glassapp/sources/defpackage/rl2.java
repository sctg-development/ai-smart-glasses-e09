package defpackage;

import android.view.KeyEvent;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;

/* JADX INFO: loaded from: classes.dex */
public interface rl2 {
    void acceptStylusHandwritingDelegation();

    void hideSoftInput();

    void prepareStylusHandwritingDelegation();

    void restartInput();

    void sendKeyEvent(@dza KeyEvent keyEvent);

    void showSoftInput();

    void startStylusHandwriting();

    void updateCursorAnchorInfo(@dza CursorAnchorInfo cursorAnchorInfo);

    void updateExtractedText(int i, @dza ExtractedText extractedText);

    void updateSelection(int i, int i2, int i3, int i4);
}
