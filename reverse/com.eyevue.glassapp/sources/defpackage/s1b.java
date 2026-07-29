package defpackage;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes.dex */
@smd(34)
public class s1b extends p1b {
    public s1b(@dza InputConnection inputConnection, @dza gm6<? super m1b, u1h> gm6Var) {
        super(inputConnection, gm6Var);
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(@dza HandwritingGesture handwritingGesture, @k1b Executor executor, @k1b IntConsumer intConsumer) {
        InputConnection inputConnectionB = b();
        if (inputConnectionB != null) {
            inputConnectionB.performHandwritingGesture(handwritingGesture, executor, intConsumer);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(@dza PreviewableHandwritingGesture previewableHandwritingGesture, @k1b CancellationSignal cancellationSignal) {
        InputConnection inputConnectionB = b();
        if (inputConnectionB != null) {
            return inputConnectionB.previewHandwritingGesture(previewableHandwritingGesture, cancellationSignal);
        }
        return false;
    }
}
