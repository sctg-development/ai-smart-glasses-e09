package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.R;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.pkb;
import defpackage.t7g;
import defpackage.vfh;
import defpackage.vth;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ScrimInsetsFrameLayout extends FrameLayout {

    @l1b
    public Drawable a;
    public Rect b;
    public Rect c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean m;

    public class a implements pkb {
        public a() {
        }

        @Override // defpackage.pkb
        public vth onApplyWindowInsets(View view, @kya vth vthVar) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.b == null) {
                scrimInsetsFrameLayout.b = new Rect();
            }
            ScrimInsetsFrameLayout.this.b.set(vthVar.getSystemWindowInsetLeft(), vthVar.getSystemWindowInsetTop(), vthVar.getSystemWindowInsetRight(), vthVar.getSystemWindowInsetBottom());
            ScrimInsetsFrameLayout.this.a(vthVar);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!vthVar.hasSystemWindowInsets() || ScrimInsetsFrameLayout.this.a == null);
            vfh.postInvalidateOnAnimation(ScrimInsetsFrameLayout.this);
            return vthVar.consumeSystemWindowInsets();
        }
    }

    public ScrimInsetsFrameLayout(@kya Context context) {
        this(context, null);
    }

    public void a(vth vthVar) {
    }

    @Override // android.view.View
    public void draw(@kya Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.b == null || this.a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.d) {
            this.c.set(0, 0, width, this.b.top);
            this.a.setBounds(this.c);
            this.a.draw(canvas);
        }
        if (this.e) {
            this.c.set(0, height - this.b.bottom, width, height);
            this.a.setBounds(this.c);
            this.a.draw(canvas);
        }
        if (this.f) {
            Rect rect = this.c;
            Rect rect2 = this.b;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.a.setBounds(this.c);
            this.a.draw(canvas);
        }
        if (this.m) {
            Rect rect3 = this.c;
            Rect rect4 = this.b;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.a.setBounds(this.c);
            this.a.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.e = z;
    }

    public void setDrawLeftInsetForeground(boolean z) {
        this.f = z;
    }

    public void setDrawRightInsetForeground(boolean z) {
        this.m = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.d = z;
    }

    public void setScrimInsetForeground(@l1b Drawable drawable) {
        this.a = drawable;
    }

    public ScrimInsetsFrameLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new Rect();
        this.d = true;
        this.e = true;
        this.f = true;
        this.m = true;
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context, attributeSet, R.styleable.ScrimInsetsFrameLayout, i, R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.a = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ScrimInsetsFrameLayout_insetForeground);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(true);
        vfh.setOnApplyWindowInsetsListener(this, new a());
    }
}
