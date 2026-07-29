package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import defpackage.iu2;

/* JADX INFO: loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    public static final String t1 = "Layer";
    public float H;
    public float L;
    public float M;
    public ConstraintLayout N;
    public float Q;
    public float g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public float l1;
    public float m1;
    public boolean n1;
    public View[] o1;
    public float p1;
    public float q1;
    public boolean r1;
    public boolean s1;

    public Layer(Context context) {
        super(context);
        this.H = Float.NaN;
        this.L = Float.NaN;
        this.M = Float.NaN;
        this.Q = 1.0f;
        this.g1 = 1.0f;
        this.h1 = Float.NaN;
        this.i1 = Float.NaN;
        this.j1 = Float.NaN;
        this.k1 = Float.NaN;
        this.l1 = Float.NaN;
        this.m1 = Float.NaN;
        this.n1 = true;
        this.o1 = null;
        this.p1 = 0.0f;
        this.q1 = 0.0f;
    }

    private void reCacheViews() {
        int i;
        if (this.N == null || (i = this.b) == 0) {
            return;
        }
        View[] viewArr = this.o1;
        if (viewArr == null || viewArr.length != i) {
            this.o1 = new View[i];
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            this.o1[i2] = this.N.getViewById(this.a[i2]);
        }
    }

    private void transform() {
        if (this.N == null) {
            return;
        }
        if (this.o1 == null) {
            reCacheViews();
        }
        f();
        double radians = Float.isNaN(this.M) ? 0.0d : Math.toRadians(this.M);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f = this.Q;
        float f2 = f * fCos;
        float f3 = this.g1;
        float f4 = (-f3) * fSin;
        float f5 = f * fSin;
        float f6 = f3 * fCos;
        for (int i = 0; i < this.b; i++) {
            View view = this.o1[i];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f7 = left - this.h1;
            float f8 = top - this.i1;
            float f9 = (((f2 * f7) + (f4 * f8)) - f7) + this.p1;
            float f10 = (((f7 * f5) + (f6 * f8)) - f8) + this.q1;
            view.setTranslationX(f9);
            view.setTranslationY(f10);
            view.setScaleY(this.g1);
            view.setScaleX(this.Q);
            if (!Float.isNaN(this.M)) {
                view.setRotation(this.M);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void c(ConstraintLayout container) {
        b(container);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void e(AttributeSet attrs) {
        super.e(attrs);
        this.e = false;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_android_visibility) {
                    this.r1 = true;
                } else if (index == R.styleable.ConstraintLayout_Layout_android_elevation) {
                    this.s1 = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void f() {
        if (this.N == null) {
            return;
        }
        if (this.n1 || Float.isNaN(this.h1) || Float.isNaN(this.i1)) {
            if (!Float.isNaN(this.H) && !Float.isNaN(this.L)) {
                this.i1 = this.L;
                this.h1 = this.H;
                return;
            }
            View[] viewArrD = d(this.N);
            int left = viewArrD[0].getLeft();
            int top = viewArrD[0].getTop();
            int right = viewArrD[0].getRight();
            int bottom = viewArrD[0].getBottom();
            for (int i = 0; i < this.b; i++) {
                View view = viewArrD[i];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.j1 = right;
            this.k1 = bottom;
            this.l1 = left;
            this.m1 = top;
            if (Float.isNaN(this.H)) {
                this.h1 = (left + right) / 2;
            } else {
                this.h1 = this.H;
            }
            if (Float.isNaN(this.L)) {
                this.i1 = (top + bottom) / 2;
            } else {
                this.i1 = this.L;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = (ConstraintLayout) getParent();
        if (this.r1 || this.s1) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.b; i++) {
                View viewById = this.N.getViewById(this.a[i]);
                if (viewById != null) {
                    if (this.r1) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.s1 && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float elevation) {
        super.setElevation(elevation);
        a();
    }

    @Override // android.view.View
    public void setPivotX(float pivotX) {
        this.H = pivotX;
        transform();
    }

    @Override // android.view.View
    public void setPivotY(float pivotY) {
        this.L = pivotY;
        transform();
    }

    @Override // android.view.View
    public void setRotation(float angle) {
        this.M = angle;
        transform();
    }

    @Override // android.view.View
    public void setScaleX(float scaleX) {
        this.Q = scaleX;
        transform();
    }

    @Override // android.view.View
    public void setScaleY(float scaleY) {
        this.g1 = scaleY;
        transform();
    }

    @Override // android.view.View
    public void setTranslationX(float dx) {
        this.p1 = dx;
        transform();
    }

    @Override // android.view.View
    public void setTranslationY(float dy) {
        this.q1 = dy;
        transform();
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        a();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void updatePostLayout(ConstraintLayout container) {
        reCacheViews();
        this.h1 = Float.NaN;
        this.i1 = Float.NaN;
        iu2 constraintWidget = ((ConstraintLayout.b) getLayoutParams()).getConstraintWidget();
        constraintWidget.setWidth(0);
        constraintWidget.setHeight(0);
        f();
        layout(((int) this.l1) - getPaddingLeft(), ((int) this.m1) - getPaddingTop(), ((int) this.j1) + getPaddingRight(), ((int) this.k1) + getPaddingBottom());
        transform();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void updatePreDraw(ConstraintLayout container) {
        this.N = container;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.M = rotation;
        } else {
            if (Float.isNaN(this.M)) {
                return;
            }
            this.M = rotation;
        }
    }

    public Layer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.H = Float.NaN;
        this.L = Float.NaN;
        this.M = Float.NaN;
        this.Q = 1.0f;
        this.g1 = 1.0f;
        this.h1 = Float.NaN;
        this.i1 = Float.NaN;
        this.j1 = Float.NaN;
        this.k1 = Float.NaN;
        this.l1 = Float.NaN;
        this.m1 = Float.NaN;
        this.n1 = true;
        this.o1 = null;
        this.p1 = 0.0f;
        this.q1 = 0.0f;
    }

    public Layer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.H = Float.NaN;
        this.L = Float.NaN;
        this.M = Float.NaN;
        this.Q = 1.0f;
        this.g1 = 1.0f;
        this.h1 = Float.NaN;
        this.i1 = Float.NaN;
        this.j1 = Float.NaN;
        this.k1 = Float.NaN;
        this.l1 = Float.NaN;
        this.m1 = Float.NaN;
        this.n1 = true;
        this.o1 = null;
        this.p1 = 0.0f;
        this.q1 = 0.0f;
    }
}
