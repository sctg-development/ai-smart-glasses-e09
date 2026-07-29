package defpackage;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes.dex */
@smd(34)
public final class x00 {

    @dza
    public static final x00 a = new x00();

    private x00() {
    }

    @la4
    public final void performHandwritingGesture(@dza v4g v4gVar, @dza HandwritingGesture handwritingGesture, @k1b Executor executor, @k1b final IntConsumer intConsumer) {
        final int iPerformHandwritingGesture = v4gVar.performHandwritingGesture(handwritingGesture);
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new Runnable() { // from class: w00
                @Override // java.lang.Runnable
                public final void run() {
                    intConsumer.accept(iPerformHandwritingGesture);
                }
            });
        } else {
            intConsumer.accept(iPerformHandwritingGesture);
        }
    }

    @la4
    public final boolean previewHandwritingGesture(@dza v4g v4gVar, @dza PreviewableHandwritingGesture previewableHandwritingGesture, @k1b CancellationSignal cancellationSignal) {
        return v4gVar.previewHandwritingGesture(previewableHandwritingGesture, cancellationSignal);
    }
}
