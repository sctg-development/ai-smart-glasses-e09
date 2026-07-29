package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.f4h;
import defpackage.l1b;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class AspectRatioFrameLayout extends FrameLayout {
    public static final int C = 3;
    public static final int F = 4;
    public static final float H = 0.01f;
    public static final int e = 0;
    public static final int f = 1;
    public static final int m = 2;
    public final c a;

    @l1b
    public b b;
    public float c;
    public int d;

    public interface b {
        void onAspectRatioUpdated(float f, float f2, boolean z);
    }

    public final class c implements Runnable {
        public float a;
        public float b;
        public boolean c;
        public boolean d;

        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d = false;
            if (AspectRatioFrameLayout.this.b == null) {
                return;
            }
            AspectRatioFrameLayout.this.b.onAspectRatioUpdated(this.a, this.b, this.c);
        }

        public void scheduleUpdate(float f, float f2, boolean z) {
            this.a = f;
            this.b = f2;
            this.c = z;
            if (this.d) {
                return;
            }
            this.d = true;
            AspectRatioFrameLayout.this.post(this);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public int getResizeMode() {
        return this.d;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        float f2;
        float f3;
        super.onMeasure(i, i2);
        if (this.c <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f4 = measuredWidth;
        float f5 = measuredHeight;
        float f6 = f4 / f5;
        float f7 = (this.c / f6) - 1.0f;
        if (Math.abs(f7) <= 0.01f) {
            this.a.scheduleUpdate(this.c, f6, false);
            return;
        }
        int i3 = this.d;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    f2 = this.c;
                } else if (i3 == 4) {
                    if (f7 > 0.0f) {
                        f2 = this.c;
                    } else {
                        f3 = this.c;
                    }
                }
                measuredWidth = (int) (f5 * f2);
            } else {
                f3 = this.c;
            }
            measuredHeight = (int) (f4 / f3);
        } else if (f7 > 0.0f) {
            f3 = this.c;
            measuredHeight = (int) (f4 / f3);
        } else {
            f2 = this.c;
            measuredWidth = (int) (f5 * f2);
        }
        this.a.scheduleUpdate(this.c, f6, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f2) {
        if (this.c != f2) {
            this.c = f2;
            requestLayout();
        }
    }

    public void setAspectRatioListener(@l1b b bVar) {
        this.b = bVar;
    }

    public void setResizeMode(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.d = typedArrayObtainStyledAttributes.getInt(R.styleable.AspectRatioFrameLayout_resize_mode, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.a = new c();
    }
}
