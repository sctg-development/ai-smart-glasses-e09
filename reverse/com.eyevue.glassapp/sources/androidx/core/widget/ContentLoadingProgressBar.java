package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import defpackage.kya;
import defpackage.l1b;
import defpackage.xzg;

/* JADX INFO: loaded from: classes3.dex */
public class ContentLoadingProgressBar extends ProgressBar {
    public static final int C = 500;
    public static final int m = 500;
    public long a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final Runnable e;
    public final Runnable f;

    public ContentLoadingProgressBar(@kya Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @xzg
    public void hideOnUiThread() {
        this.d = true;
        removeCallbacks(this.f);
        this.c = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.a;
        long j2 = jCurrentTimeMillis - j;
        if (j2 >= 500 || j == -1) {
            setVisibility(8);
        } else {
            if (this.b) {
                return;
            }
            postDelayed(this.e, 500 - j2);
            this.b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.b = false;
        this.a = -1L;
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        this.c = false;
        if (this.d) {
            return;
        }
        this.a = System.currentTimeMillis();
        setVisibility(0);
    }

    private void removeCallbacks() {
        removeCallbacks(this.e);
        removeCallbacks(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @xzg
    public void showOnUiThread() {
        this.a = -1L;
        this.d = false;
        removeCallbacks(this.e);
        this.b = false;
        if (this.c) {
            return;
        }
        postDelayed(this.f, 500L);
        this.c = true;
    }

    public void hide() {
        post(new Runnable() { // from class: kw2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.hideOnUiThread();
            }
        });
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks();
    }

    public void show() {
        post(new Runnable() { // from class: jw2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.showOnUiThread();
            }
        });
    }

    public ContentLoadingProgressBar(@kya Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = -1L;
        this.b = false;
        this.c = false;
        this.d = false;
        this.e = new Runnable() { // from class: hw2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        };
        this.f = new Runnable() { // from class: iw2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$1();
            }
        };
    }
}
