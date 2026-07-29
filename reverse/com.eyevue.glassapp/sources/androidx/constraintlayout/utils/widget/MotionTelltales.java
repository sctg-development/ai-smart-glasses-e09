package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R;

/* JADX INFO: loaded from: classes.dex */
public class MotionTelltales extends MockView {
    public static final String k1 = "MotionTelltales";
    public Paint M;
    public MotionLayout N;
    public float[] Q;
    public Matrix g1;
    public int h1;
    public int i1;
    public float j1;

    public MotionTelltales(Context context) {
        super(context);
        this.M = new Paint();
        this.Q = new float[2];
        this.g1 = new Matrix();
        this.h1 = 0;
        this.i1 = -65281;
        this.j1 = 0.25f;
        init(context, null);
    }

    private void init(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.MotionTelltales);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.MotionTelltales_telltales_tailColor) {
                    this.i1 = typedArrayObtainStyledAttributes.getColor(index, this.i1);
                } else if (index == R.styleable.MotionTelltales_telltales_velocityMode) {
                    this.h1 = typedArrayObtainStyledAttributes.getInt(index, this.h1);
                } else if (index == R.styleable.MotionTelltales_telltales_tailScale) {
                    this.j1 = typedArrayObtainStyledAttributes.getFloat(index, this.j1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.M.setColor(this.i1);
        this.M.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.g1);
        if (this.N == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.N = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i = 0; i < 5; i++) {
            float f = fArr[i];
            for (int i2 = 0; i2 < 5; i2++) {
                float f2 = fArr[i2];
                this.N.getViewVelocity(this, f2, f, this.Q, this.h1);
                this.g1.mapVectors(this.Q);
                float f3 = width * f2;
                float f4 = height * f;
                float[] fArr2 = this.Q;
                float f5 = fArr2[0];
                float f6 = this.j1;
                float f7 = f4 - (fArr2[1] * f6);
                this.g1.mapVectors(fArr2);
                canvas.drawLine(f3, f4, f3 - (f5 * f6), f7, this.M);
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        postInvalidate();
    }

    public void setText(CharSequence text) {
        this.f = text.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.M = new Paint();
        this.Q = new float[2];
        this.g1 = new Matrix();
        this.h1 = 0;
        this.i1 = -65281;
        this.j1 = 0.25f;
        init(context, attrs);
    }

    public MotionTelltales(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.M = new Paint();
        this.Q = new float[2];
        this.g1 = new Matrix();
        this.h1 = 0;
        this.i1 = -65281;
        this.j1 = 0.25f;
        init(context, attrs);
    }
}
