package defpackage;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes.dex */
@smd(34)
public final class v00 {

    @dza
    public static final v00 a = new v00();

    private v00() {
    }

    @la4
    public final void performHandwritingGesture(@k1b dr8 dr8Var, @k1b k3g k3gVar, @dza HandwritingGesture handwritingGesture, @k1b bgh bghVar, @k1b Executor executor, @k1b final IntConsumer intConsumer, @dza gm6<? super go4, u1h> gm6Var) {
        final int iPerformHandwritingGesture$foundation_release = dr8Var != null ? x37.a.performHandwritingGesture$foundation_release(dr8Var, handwritingGesture, k3gVar, bghVar, gm6Var) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new Runnable() { // from class: u00
                @Override // java.lang.Runnable
                public final void run() {
                    intConsumer.accept(iPerformHandwritingGesture$foundation_release);
                }
            });
        } else {
            intConsumer.accept(iPerformHandwritingGesture$foundation_release);
        }
    }

    @la4
    public final boolean previewHandwritingGesture(@k1b dr8 dr8Var, @k1b k3g k3gVar, @dza PreviewableHandwritingGesture previewableHandwritingGesture, @k1b CancellationSignal cancellationSignal) {
        if (dr8Var != null) {
            return x37.a.previewHandwritingGesture$foundation_release(dr8Var, previewableHandwritingGesture, k3gVar, cancellationSignal);
        }
        return false;
    }
}
