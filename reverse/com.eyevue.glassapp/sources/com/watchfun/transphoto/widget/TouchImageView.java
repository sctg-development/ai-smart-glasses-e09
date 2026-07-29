package com.watchfun.transphoto.widget;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.kya;

/* JADX INFO: loaded from: classes6.dex */
public class TouchImageView extends AppCompatImageView {
    public static final int m1 = 0;
    public static final int n1 = 1;
    public static final int o1 = 2;
    public static final int p1 = 3;
    public float[] C;
    public float F;
    public GestureDetector H;
    public int L;
    public int M;
    public float N;
    public float Q;
    public Matrix a;
    public int b;
    public PointF c;
    public PointF d;
    public float e;
    public float f;
    public float g1;
    public int h1;
    public int i1;
    public ScaleGestureDetector j1;
    public Context k1;
    public c l1;

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            RectF matrixRectf = TouchImageView.this.getMatrixRectf();
            TouchImageView.this.j1.onTouchEvent(motionEvent);
            TouchImageView.this.H.onTouchEvent(motionEvent);
            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            if (action == 0) {
                if (matrixRectf.width() - TouchImageView.this.getWidth() > 10.0f || matrixRectf.height() - TouchImageView.this.getHeight() > 10.0f) {
                    TouchImageView.this.getParent().requestDisallowInterceptTouchEvent(true);
                }
                TouchImageView.this.c.set(pointF);
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.d.set(touchImageView.c);
                TouchImageView.this.b = 1;
            } else if (action == 1) {
                TouchImageView touchImageView2 = TouchImageView.this;
                touchImageView2.b = 0;
                int iAbs = (int) Math.abs(pointF.x - touchImageView2.d.x);
                int iAbs2 = (int) Math.abs(pointF.y - TouchImageView.this.d.y);
                if (iAbs < 3 && iAbs2 < 3) {
                    TouchImageView.this.performClick();
                }
            } else if (action == 2) {
                if (motionEvent.getPointerCount() == 2) {
                    TouchImageView.this.getParent().requestDisallowInterceptTouchEvent(true);
                }
                TouchImageView touchImageView3 = TouchImageView.this;
                if (touchImageView3.b == 1) {
                    float f = pointF.x;
                    PointF pointF2 = touchImageView3.c;
                    float f2 = f - pointF2.x;
                    float f3 = pointF.y - pointF2.y;
                    float fixDragTrans = touchImageView3.getFixDragTrans(f2, touchImageView3.L, touchImageView3.Q * touchImageView3.N);
                    TouchImageView touchImageView4 = TouchImageView.this;
                    TouchImageView.this.a.postTranslate(fixDragTrans, touchImageView4.getFixDragTrans(f3, touchImageView4.M, touchImageView4.g1 * touchImageView4.N));
                    TouchImageView.this.fixTrans();
                    TouchImageView.this.c.set(pointF.x, pointF.y);
                }
            } else if (action == 6) {
                TouchImageView.this.b = 0;
            }
            TouchImageView touchImageView5 = TouchImageView.this;
            touchImageView5.setImageMatrix(touchImageView5.a);
            TouchImageView.this.invalidate();
            return true;
        }
    }

    public class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TouchImageView touchImageView = TouchImageView.this;
            float f = touchImageView.N;
            float f2 = touchImageView.f;
            if (f >= f2) {
                touchImageView.N = touchImageView.e;
            } else {
                touchImageView.N = f2;
            }
            float f3 = touchImageView.N;
            if (f3 == touchImageView.e) {
                touchImageView.resetToDefault();
            } else {
                touchImageView.a.postScale(f3 / f, f3 / f, motionEvent.getX(), motionEvent.getY());
            }
            TouchImageView.this.fixTrans();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@kya MotionEvent motionEvent) {
            if (TouchImageView.this.l1 == null) {
                return true;
            }
            TouchImageView.this.l1.onClick();
            return true;
        }

        public /* synthetic */ b(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    public interface c {
        void onClick();
    }

    public class d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private d() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0045  */
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float f;
            int i;
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            TouchImageView touchImageView = TouchImageView.this;
            float f2 = touchImageView.N;
            float f3 = f2 * scaleFactor;
            touchImageView.N = f3;
            float f4 = touchImageView.f;
            if (f3 <= f4) {
                f4 = touchImageView.e;
                if (f3 < f4) {
                    touchImageView.N = f4;
                }
                float f5 = touchImageView.Q;
                float f6 = touchImageView.N;
                f = f5 * f6;
                i = touchImageView.L;
                if (f > i || touchImageView.g1 * f6 <= touchImageView.M) {
                    touchImageView.a.postScale(scaleFactor, scaleFactor, i / 2, touchImageView.M / 2);
                } else {
                    touchImageView.a.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                }
                TouchImageView.this.fixTrans();
                return true;
            }
            touchImageView.N = f4;
            scaleFactor = f4 / f2;
            float f7 = touchImageView.Q;
            float f8 = touchImageView.N;
            f = f7 * f8;
            i = touchImageView.L;
            if (f > i) {
                touchImageView.a.postScale(scaleFactor, scaleFactor, i / 2, touchImageView.M / 2);
            } else {
                touchImageView.a.postScale(scaleFactor, scaleFactor, i / 2, touchImageView.M / 2);
            }
            TouchImageView.this.fixTrans();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.b = 2;
            return true;
        }

        public /* synthetic */ d(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    public TouchImageView(Context context) {
        super(context);
        this.b = 0;
        this.c = new PointF();
        this.d = new PointF();
        this.e = 1.0f;
        this.f = 2.0f;
        this.N = 1.0f;
        sharedConstructing(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getMatrixRectf() {
        Matrix matrix = this.a;
        Drawable drawable = getDrawable();
        RectF rectF = new RectF();
        if (drawable != null) {
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(rectF);
        }
        return rectF;
    }

    private float getScale() {
        float[] fArr = new float[9];
        this.a.getValues(fArr);
        return fArr[0];
    }

    private void sharedConstructing(Context context) {
        super.setClickable(true);
        this.k1 = context;
        a aVar = null;
        this.j1 = new ScaleGestureDetector(context, new d(this, aVar));
        this.H = new GestureDetector(context, new b(this, aVar));
        Matrix matrix = new Matrix();
        this.a = matrix;
        this.C = new float[9];
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
        setOnTouchListener(new a());
    }

    public void fixTrans() {
        this.a.getValues(this.C);
        float[] fArr = this.C;
        float f = fArr[2];
        float f2 = fArr[5];
        float fixTrans = getFixTrans(f, this.L, this.Q * this.N);
        float fixTrans2 = getFixTrans(f2, this.M, this.g1 * this.N);
        if (fixTrans == 0.0f && fixTrans2 == 0.0f) {
            return;
        }
        this.a.postTranslate(fixTrans, fixTrans2);
    }

    public float getFixDragTrans(float f, float f2, float f3) {
        if (f3 <= f2) {
            return 0.0f;
        }
        return f;
    }

    public float getFixTrans(float f, float f2, float f3) {
        float f4;
        float f5;
        if (f3 <= f2) {
            f5 = f2 - f3;
            f4 = 0.0f;
        } else {
            f4 = f2 - f3;
            f5 = 0.0f;
        }
        if (f < f4) {
            return (-f) + f4;
        }
        if (f > f5) {
            return (-f) + f5;
        }
        return 0.0f;
    }

    public boolean isScale() {
        return this.F < getScale();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.M = size;
        int i3 = this.i1;
        int i4 = this.L;
        if ((i3 == i4 && i3 == size) || i4 == 0 || size == 0) {
            return;
        }
        this.i1 = size;
        this.h1 = i4;
        if (this.N == 1.0f) {
            Drawable drawable = getDrawable();
            if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
                return;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            StringBuilder sb = new StringBuilder();
            sb.append("bmWidth: ");
            sb.append(intrinsicWidth);
            sb.append(" bmHeight : ");
            sb.append(intrinsicHeight);
            float f = intrinsicWidth;
            float f2 = intrinsicHeight;
            float fMin = Math.min(this.L / f, this.M / f2);
            this.a.setScale(fMin, fMin);
            this.F = fMin;
            float f3 = (this.M - (f2 * fMin)) / 2.0f;
            float f4 = (this.L - (fMin * f)) / 2.0f;
            this.a.postTranslate(f4, f3);
            this.Q = this.L - (f4 * 2.0f);
            this.g1 = this.M - (f3 * 2.0f);
            setImageMatrix(this.a);
        }
        fixTrans();
    }

    public void resetToDefault() {
        Drawable drawable;
        this.L = getWidth();
        int height = getHeight();
        this.M = height;
        if (this.L == 0 || height == 0 || (drawable = getDrawable()) == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float fMin = Math.min(this.L / intrinsicWidth, this.M / intrinsicHeight);
        this.a.reset();
        this.a.setScale(fMin, fMin);
        float f = (this.M - (intrinsicHeight * fMin)) / 2.0f;
        float f2 = (this.L - (intrinsicWidth * fMin)) / 2.0f;
        this.a.postTranslate(f2, f);
        this.N = 1.0f;
        this.F = fMin;
        this.Q = this.L - (f2 * 2.0f);
        this.g1 = this.M - (f * 2.0f);
        fixTrans();
        setImageMatrix(this.a);
        invalidate();
        this.b = 0;
    }

    public void setMaxZoom(float f) {
        this.f = f;
    }

    public void setOnClickListener(c cVar) {
        this.l1 = cVar;
    }

    public TouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.c = new PointF();
        this.d = new PointF();
        this.e = 1.0f;
        this.f = 2.0f;
        this.N = 1.0f;
        sharedConstructing(context);
    }
}
