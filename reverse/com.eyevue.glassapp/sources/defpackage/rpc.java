package defpackage;

import android.os.Build;
import android.text.Spanned;
import android.util.Log;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class rpc implements ch9.b {
    public final Executor a;

    public class a implements Runnable {
        public final /* synthetic */ WeakReference a;
        public final /* synthetic */ Spanned b;
        public final /* synthetic */ TextView.BufferType c;
        public final /* synthetic */ Runnable d;

        public a(WeakReference weakReference, Spanned spanned, TextView.BufferType bufferType, Runnable runnable) {
            this.a = weakReference;
            this.b = spanned;
            this.c = bufferType;
            this.d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                gpc gpcVarPrecomputedText = rpc.precomputedText((TextView) this.a.get(), this.b);
                if (gpcVarPrecomputedText != null) {
                    rpc.applyText((TextView) this.a.get(), gpcVarPrecomputedText, this.c, this.d);
                }
            } catch (Throwable th) {
                Log.e("PrecomputdTxtSetterCmpt", "Exception during pre-computing text", th);
                rpc.applyText((TextView) this.a.get(), this.b, this.c, this.d);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ Spanned b;
        public final /* synthetic */ TextView.BufferType c;
        public final /* synthetic */ Runnable d;

        public b(TextView textView, Spanned spanned, TextView.BufferType bufferType, Runnable runnable) {
            this.a = textView;
            this.b = spanned;
            this.c = bufferType;
            this.d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setText(this.b, this.c);
            this.d.run();
        }
    }

    public rpc(@kya Executor executor) {
        this.a = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void applyText(@l1b TextView textView, @kya Spanned spanned, @kya TextView.BufferType bufferType, @kya Runnable runnable) {
        if (textView != null) {
            textView.post(new b(textView, spanned, bufferType, runnable));
        }
    }

    @kya
    public static rpc create(@kya Executor executor) {
        return new rpc(executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l1b
    public static gpc precomputedText(@l1b TextView textView, @kya Spanned spanned) {
        gpc.b bVarBuild;
        if (textView == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            bVarBuild = new gpc.b(textView.getTextMetricsParams());
        } else {
            gpc.b.a aVar = new gpc.b.a(textView.getPaint());
            aVar.setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            bVarBuild = aVar.build();
        }
        return gpc.create(spanned, bVarBuild);
    }

    @Override // ch9.b
    public void setText(@kya TextView textView, @kya Spanned spanned, @kya TextView.BufferType bufferType, @kya Runnable runnable) {
        this.a.execute(new a(new WeakReference(textView), spanned, bufferType, runnable));
    }
}
