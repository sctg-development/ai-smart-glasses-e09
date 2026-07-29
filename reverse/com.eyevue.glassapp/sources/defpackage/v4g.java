package defpackage;

import android.os.CancellationSignal;
import android.view.KeyEvent;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;

/* JADX INFO: loaded from: classes.dex */
public interface v4g {
    @dza
    f2g getText();

    boolean onCommitContent(@dza bng bngVar);

    /* JADX INFO: renamed from: onImeAction-KlQnJC8 */
    void mo2240onImeActionKlQnJC8(int i);

    int performHandwritingGesture(@dza HandwritingGesture handwritingGesture);

    boolean previewHandwritingGesture(@dza PreviewableHandwritingGesture previewableHandwritingGesture, @k1b CancellationSignal cancellationSignal);

    void requestCursorUpdates(int i);

    void requestEdit(@dza gm6<? super lo4, u1h> gm6Var);

    void sendKeyEvent(@dza KeyEvent keyEvent);
}
