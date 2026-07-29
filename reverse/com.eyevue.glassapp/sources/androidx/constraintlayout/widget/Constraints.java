package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class Constraints extends ViewGroup {
    public static final String b = "Constraints";
    public d a;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void init(AttributeSet attrs) {
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    public d getConstraintSet() {
        if (this.a == null) {
            this.a = new d();
        }
        this.a.clone(this);
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b2) {
    }

    @Override // android.view.ViewGroup
    public a generateLayoutParams(AttributeSet attrs) {
        return new a(getContext(), attrs);
    }

    public Constraints(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(attrs);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        return new ConstraintLayout.b(p);
    }

    public Constraints(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(attrs);
        super.setVisibility(8);
    }

    public static class a extends ConstraintLayout.b {
        public float V0;
        public boolean W0;
        public float X0;
        public float Y0;
        public float Z0;
        public float a1;
        public float b1;
        public float c1;
        public float d1;
        public float e1;
        public float f1;
        public float g1;
        public float h1;

        public a(int width, int height) {
            super(width, height);
            this.V0 = 1.0f;
            this.W0 = false;
            this.X0 = 0.0f;
            this.Y0 = 0.0f;
            this.Z0 = 0.0f;
            this.a1 = 0.0f;
            this.b1 = 1.0f;
            this.c1 = 1.0f;
            this.d1 = 0.0f;
            this.e1 = 0.0f;
            this.f1 = 0.0f;
            this.g1 = 0.0f;
            this.h1 = 0.0f;
        }

        public a(a source) {
            super((ConstraintLayout.b) source);
            this.V0 = 1.0f;
            this.W0 = false;
            this.X0 = 0.0f;
            this.Y0 = 0.0f;
            this.Z0 = 0.0f;
            this.a1 = 0.0f;
            this.b1 = 1.0f;
            this.c1 = 1.0f;
            this.d1 = 0.0f;
            this.e1 = 0.0f;
            this.f1 = 0.0f;
            this.g1 = 0.0f;
            this.h1 = 0.0f;
        }

        public a(Context c, AttributeSet attrs) {
            super(c, attrs);
            this.V0 = 1.0f;
            this.W0 = false;
            this.X0 = 0.0f;
            this.Y0 = 0.0f;
            this.Z0 = 0.0f;
            this.a1 = 0.0f;
            this.b1 = 1.0f;
            this.c1 = 1.0f;
            this.d1 = 0.0f;
            this.e1 = 0.0f;
            this.f1 = 0.0f;
            this.g1 = 0.0f;
            this.h1 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = c.obtainStyledAttributes(attrs, R.styleable.ConstraintSet);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintSet_android_alpha) {
                    this.V0 = typedArrayObtainStyledAttributes.getFloat(index, this.V0);
                } else if (index == R.styleable.ConstraintSet_android_elevation) {
                    this.X0 = typedArrayObtainStyledAttributes.getFloat(index, this.X0);
                    this.W0 = true;
                } else if (index == R.styleable.ConstraintSet_android_rotationX) {
                    this.Z0 = typedArrayObtainStyledAttributes.getFloat(index, this.Z0);
                } else if (index == R.styleable.ConstraintSet_android_rotationY) {
                    this.a1 = typedArrayObtainStyledAttributes.getFloat(index, this.a1);
                } else if (index == R.styleable.ConstraintSet_android_rotation) {
                    this.Y0 = typedArrayObtainStyledAttributes.getFloat(index, this.Y0);
                } else if (index == R.styleable.ConstraintSet_android_scaleX) {
                    this.b1 = typedArrayObtainStyledAttributes.getFloat(index, this.b1);
                } else if (index == R.styleable.ConstraintSet_android_scaleY) {
                    this.c1 = typedArrayObtainStyledAttributes.getFloat(index, this.c1);
                } else if (index == R.styleable.ConstraintSet_android_transformPivotX) {
                    this.d1 = typedArrayObtainStyledAttributes.getFloat(index, this.d1);
                } else if (index == R.styleable.ConstraintSet_android_transformPivotY) {
                    this.e1 = typedArrayObtainStyledAttributes.getFloat(index, this.e1);
                } else if (index == R.styleable.ConstraintSet_android_translationX) {
                    this.f1 = typedArrayObtainStyledAttributes.getFloat(index, this.f1);
                } else if (index == R.styleable.ConstraintSet_android_translationY) {
                    this.g1 = typedArrayObtainStyledAttributes.getFloat(index, this.g1);
                } else if (index == R.styleable.ConstraintSet_android_translationZ) {
                    this.h1 = typedArrayObtainStyledAttributes.getFloat(index, this.h1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
