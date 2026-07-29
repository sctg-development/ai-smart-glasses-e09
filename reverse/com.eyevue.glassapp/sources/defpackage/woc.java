package defpackage;

import android.text.Spanned;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class woc implements ch9.b {

    @l1b
    public final Executor a;

    public woc(@l1b Executor executor) {
        this.a = executor;
    }

    @kya
    public static woc create(@l1b Executor executor) {
        return new woc(executor);
    }

    @Override // ch9.b
    public void setText(@kya TextView textView, @kya Spanned spanned, @kya TextView.BufferType bufferType, @kya Runnable runnable) {
        if (textView instanceof AppCompatTextView) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) textView;
            appCompatTextView.setTextFuture(gpc.getTextFuture(spanned, appCompatTextView.getTextMetricsParamsCompat(), this.a));
            runnable.run();
        } else {
            throw new IllegalStateException("TextView provided is not an instance of AppCompatTextView, cannot call setTextFuture(), textView: " + textView);
        }
    }

    @kya
    public static woc create() {
        return new woc(null);
    }
}
