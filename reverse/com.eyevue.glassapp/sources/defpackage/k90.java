package defpackage;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import io.noties.markwon.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k90 {

    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ TextView a;

        public a(TextView textView) {
            this.a = textView;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            k90.unschedule(this.a);
            view.removeOnAttachStateChangeListener(this);
            view.setTag(R.id.markwon_drawables_scheduler, null);
        }
    }

    public static class b implements Drawable.Callback {
        public final TextView a;
        public final InterfaceC0466b b;
        public Rect c;

        public class a implements Runnable {
            public final /* synthetic */ Drawable a;

            public a(Drawable drawable) {
                this.a = drawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.invalidateDrawable(this.a);
            }
        }

        /* JADX INFO: renamed from: k90$b$b, reason: collision with other inner class name */
        public interface InterfaceC0466b {
            void invalidate();
        }

        public b(@kya TextView textView, @kya InterfaceC0466b interfaceC0466b, Rect rect) {
            this.a = textView;
            this.b = interfaceC0466b;
            this.c = new Rect(rect);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@kya Drawable drawable) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.a.post(new a(drawable));
                return;
            }
            Rect bounds = drawable.getBounds();
            if (this.c.equals(bounds)) {
                this.a.postInvalidate();
            } else {
                this.b.invalidate();
                this.c = new Rect(bounds);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@kya Drawable drawable, @kya Runnable runnable, long j) {
            this.a.postDelayed(runnable, j - SystemClock.uptimeMillis());
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@kya Drawable drawable, @kya Runnable runnable) {
            this.a.removeCallbacks(runnable);
        }
    }

    public static class c implements b.InterfaceC0466b, Runnable {
        public final TextView a;

        public c(@kya TextView textView) {
            this.a = textView;
        }

        @Override // k90.b.InterfaceC0466b
        public void invalidate() {
            this.a.removeCallbacks(this);
            this.a.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = this.a;
            textView.setText(textView.getText());
        }
    }

    private k90() {
    }

    @l1b
    private static l90[] extractSpans(@kya TextView textView) {
        CharSequence text = textView.getText();
        int length = text != null ? text.length() : 0;
        if (length == 0 || !(text instanceof Spanned)) {
            return null;
        }
        return (l90[]) ((Spanned) text).getSpans(0, length, l90.class);
    }

    public static void schedule(@kya TextView textView) {
        Integer num = (Integer) textView.getTag(R.id.markwon_drawables_scheduler_last_text_hashcode);
        int iHashCode = textView.getText().hashCode();
        if (num == null || num.intValue() != iHashCode) {
            textView.setTag(R.id.markwon_drawables_scheduler_last_text_hashcode, Integer.valueOf(iHashCode));
            l90[] l90VarArrExtractSpans = extractSpans(textView);
            if (l90VarArrExtractSpans == null || l90VarArrExtractSpans.length <= 0) {
                return;
            }
            if (textView.getTag(R.id.markwon_drawables_scheduler) == null) {
                a aVar = new a(textView);
                textView.addOnAttachStateChangeListener(aVar);
                textView.setTag(R.id.markwon_drawables_scheduler, aVar);
            }
            c cVar = new c(textView);
            for (l90 l90Var : l90VarArrExtractSpans) {
                h90 drawable = l90Var.getDrawable();
                drawable.setCallback2(new b(textView, cVar, drawable.getBounds()));
            }
        }
    }

    public static void unschedule(@kya TextView textView) {
        if (textView.getTag(R.id.markwon_drawables_scheduler_last_text_hashcode) == null) {
            return;
        }
        textView.setTag(R.id.markwon_drawables_scheduler_last_text_hashcode, null);
        l90[] l90VarArrExtractSpans = extractSpans(textView);
        if (l90VarArrExtractSpans == null || l90VarArrExtractSpans.length <= 0) {
            return;
        }
        for (l90 l90Var : l90VarArrExtractSpans) {
            l90Var.getDrawable().setCallback2(null);
        }
    }
}
