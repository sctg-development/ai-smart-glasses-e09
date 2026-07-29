package io.noties.markwon.ext.tables;

import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {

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
            c.b(this.a);
            this.a.removeOnAttachStateChangeListener(this);
            this.a.setTag(R.id.markwon_tables_scheduler, null);
        }
    }

    public class b implements io.noties.markwon.ext.tables.b.f {
        public final Runnable a = new a();
        public final /* synthetic */ TextView b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TextView textView = b.this.b;
                textView.setText(textView.getText());
            }
        }

        public b(TextView textView) {
            this.b = textView;
        }

        @Override // io.noties.markwon.ext.tables.b.f
        public void invalidate() {
            this.b.removeCallbacks(this.a);
            this.b.post(this.a);
        }
    }

    private c() {
    }

    public static void a(@kya TextView textView) {
        Object[] objArrExtract = extract(textView);
        if (objArrExtract == null || objArrExtract.length <= 0) {
            return;
        }
        if (textView.getTag(R.id.markwon_tables_scheduler) == null) {
            a aVar = new a(textView);
            textView.addOnAttachStateChangeListener(aVar);
            textView.setTag(R.id.markwon_tables_scheduler, aVar);
        }
        b bVar = new b(textView);
        for (Object obj : objArrExtract) {
            ((io.noties.markwon.ext.tables.b) obj).invalidator(bVar);
        }
    }

    public static void b(@kya TextView textView) {
        Object[] objArrExtract = extract(textView);
        if (objArrExtract == null || objArrExtract.length <= 0) {
            return;
        }
        for (Object obj : objArrExtract) {
            ((io.noties.markwon.ext.tables.b) obj).invalidator(null);
        }
    }

    @l1b
    private static Object[] extract(@kya TextView textView) {
        CharSequence text = textView.getText();
        if (TextUtils.isEmpty(text) || !(text instanceof Spanned)) {
            return null;
        }
        return ((Spanned) text).getSpans(0, text.length(), io.noties.markwon.ext.tables.b.class);
    }
}
