package com.watchfun.transcommon.widget;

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
    static final int CLICK = 3;
    static final int DRAG = 1;
    static final int NONE = 0;
    static final int ZOOM = 2;
    Context context;
    float initScale;
    PointF last;
    float[] m;
    private GestureDetector mGestureDetector;
    ScaleGestureDetector mScaleDetector;
    Matrix matrix;
    float maxScale;
    float minScale;
    int mode;
    int oldMeasuredHeight;
    int oldMeasuredWidth;
    private OnClickListener onClickListener;
    protected float origHeight;
    protected float origWidth;
    float saveScale;
    PointF start;
    int viewHeight;
    int viewWidth;

    public class GestureListener extends GestureDetector.SimpleOnGestureListener {
        private GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TouchImageView touchImageView = TouchImageView.this;
            float f = touchImageView.saveScale;
            float f2 = touchImageView.maxScale;
            if (f >= f2) {
                touchImageView.saveScale = touchImageView.minScale;
            } else {
                touchImageView.saveScale = f2;
            }
            float f3 = touchImageView.saveScale;
            if (f3 == touchImageView.minScale) {
                touchImageView.resetToDefault();
            } else {
                touchImageView.matrix.postScale(f3 / f, f3 / f, motionEvent.getX(), motionEvent.getY());
            }
            TouchImageView.this.fixTrans();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@kya MotionEvent motionEvent) {
            if (TouchImageView.this.onClickListener == null) {
                return true;
            }
            TouchImageView.this.onClickListener.onClick();
            return true;
        }
    }

    public interface OnClickListener {
        void onClick();
    }

    public class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private ScaleListener() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0045  */
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float f;
            int i;
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            TouchImageView touchImageView = TouchImageView.this;
            float f2 = touchImageView.saveScale;
            float f3 = f2 * scaleFactor;
            touchImageView.saveScale = f3;
            float f4 = touchImageView.maxScale;
            if (f3 <= f4) {
                f4 = touchImageView.minScale;
                if (f3 < f4) {
                    touchImageView.saveScale = f4;
                }
                float f5 = touchImageView.origWidth;
                float f6 = touchImageView.saveScale;
                f = f5 * f6;
                i = touchImageView.viewWidth;
                if (f > i || touchImageView.origHeight * f6 <= touchImageView.viewHeight) {
                    touchImageView.matrix.postScale(scaleFactor, scaleFactor, i / 2, touchImageView.viewHeight / 2);
                } else {
                    touchImageView.matrix.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                }
                TouchImageView.this.fixTrans();
                return true;
            }
            touchImageView.saveScale = f4;
            scaleFactor = f4 / f2;
            float f7 = touchImageView.origWidth;
            float f8 = touchImageView.saveScale;
            f = f7 * f8;
            i = touchImageView.viewWidth;
            if (f > i) {
                touchImageView.matrix.postScale(scaleFactor, scaleFactor, i / 2, touchImageView.viewHeight / 2);
            } else {
                touchImageView.matrix.postScale(scaleFactor, scaleFactor, i / 2, touchImageView.viewHeight / 2);
            }
            TouchImageView.this.fixTrans();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.mode = 2;
            return true;
        }
    }

    public TouchImageView(Context context) {
        super(context);
        this.mode = 0;
        this.last = new PointF();
        this.start = new PointF();
        this.minScale = 1.0f;
        this.maxScale = 2.0f;
        this.saveScale = 1.0f;
        sharedConstructing(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getMatrixRectf() {
        Matrix matrix = this.matrix;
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
        this.matrix.getValues(fArr);
        return fArr[0];
    }

    private void sharedConstructing(Context context) {
        super.setClickable(true);
        this.context = context;
        this.mScaleDetector = new ScaleGestureDetector(context, new ScaleListener());
        this.mGestureDetector = new GestureDetector(context, new GestureListener());
        Matrix matrix = new Matrix();
        this.matrix = matrix;
        this.m = new float[9];
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.watchfun.transcommon.widget.TouchImageView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                RectF matrixRectf = TouchImageView.this.getMatrixRectf();
                TouchImageView.this.mScaleDetector.onTouchEvent(motionEvent);
                TouchImageView.this.mGestureDetector.onTouchEvent(motionEvent);
                PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
                int action = motionEvent.getAction();
                if (action == 0) {
                    if (matrixRectf.width() - TouchImageView.this.getWidth() > 10.0f || matrixRectf.height() - TouchImageView.this.getHeight() > 10.0f) {
                        TouchImageView.this.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    TouchImageView.this.last.set(pointF);
                    TouchImageView touchImageView = TouchImageView.this;
                    touchImageView.start.set(touchImageView.last);
                    TouchImageView.this.mode = 1;
                } else if (action == 1) {
                    TouchImageView touchImageView2 = TouchImageView.this;
                    touchImageView2.mode = 0;
                    int iAbs = (int) Math.abs(pointF.x - touchImageView2.start.x);
                    int iAbs2 = (int) Math.abs(pointF.y - TouchImageView.this.start.y);
                    if (iAbs < 3 && iAbs2 < 3) {
                        TouchImageView.this.performClick();
                    }
                } else if (action == 2) {
                    if (motionEvent.getPointerCount() == 2) {
                        TouchImageView.this.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    TouchImageView touchImageView3 = TouchImageView.this;
                    if (touchImageView3.mode == 1) {
                        float f = pointF.x;
                        PointF pointF2 = touchImageView3.last;
                        float f2 = f - pointF2.x;
                        float f3 = pointF.y - pointF2.y;
                        float fixDragTrans = touchImageView3.getFixDragTrans(f2, touchImageView3.viewWidth, touchImageView3.origWidth * touchImageView3.saveScale);
                        TouchImageView touchImageView4 = TouchImageView.this;
                        TouchImageView.this.matrix.postTranslate(fixDragTrans, touchImageView4.getFixDragTrans(f3, touchImageView4.viewHeight, touchImageView4.origHeight * touchImageView4.saveScale));
                        TouchImageView.this.fixTrans();
                        TouchImageView.this.last.set(pointF.x, pointF.y);
                    }
                } else if (action == 6) {
                    TouchImageView.this.mode = 0;
                }
                TouchImageView touchImageView5 = TouchImageView.this;
                touchImageView5.setImageMatrix(touchImageView5.matrix);
                TouchImageView.this.invalidate();
                return true;
            }
        });
    }

    public void fixTrans() {
        this.matrix.getValues(this.m);
        float[] fArr = this.m;
        float f = fArr[2];
        float f2 = fArr[5];
        float fixTrans = getFixTrans(f, this.viewWidth, this.origWidth * this.saveScale);
        float fixTrans2 = getFixTrans(f2, this.viewHeight, this.origHeight * this.saveScale);
        if (fixTrans == 0.0f && fixTrans2 == 0.0f) {
            return;
        }
        this.matrix.postTranslate(fixTrans, fixTrans2);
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
        return this.initScale < getScale();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.viewWidth = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.viewHeight = size;
        int i3 = this.oldMeasuredHeight;
        int i4 = this.viewWidth;
        if ((i3 == i4 && i3 == size) || i4 == 0 || size == 0) {
            return;
        }
        this.oldMeasuredHeight = size;
        this.oldMeasuredWidth = i4;
        if (this.saveScale == 1.0f) {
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
            float fMin = Math.min(this.viewWidth / f, this.viewHeight / f2);
            this.matrix.setScale(fMin, fMin);
            this.initScale = fMin;
            float f3 = (this.viewHeight - (f2 * fMin)) / 2.0f;
            float f4 = (this.viewWidth - (fMin * f)) / 2.0f;
            this.matrix.postTranslate(f4, f3);
            this.origWidth = this.viewWidth - (f4 * 2.0f);
            this.origHeight = this.viewHeight - (f3 * 2.0f);
            setImageMatrix(this.matrix);
        }
        fixTrans();
    }

    public void resetToDefault() {
        Drawable drawable;
        this.viewWidth = getWidth();
        int height = getHeight();
        this.viewHeight = height;
        if (this.viewWidth == 0 || height == 0 || (drawable = getDrawable()) == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float fMin = Math.min(this.viewWidth / intrinsicWidth, this.viewHeight / intrinsicHeight);
        this.matrix.reset();
        this.matrix.setScale(fMin, fMin);
        float f = (this.viewHeight - (intrinsicHeight * fMin)) / 2.0f;
        float f2 = (this.viewWidth - (intrinsicWidth * fMin)) / 2.0f;
        this.matrix.postTranslate(f2, f);
        this.saveScale = 1.0f;
        this.initScale = fMin;
        this.origWidth = this.viewWidth - (f2 * 2.0f);
        this.origHeight = this.viewHeight - (f * 2.0f);
        fixTrans();
        setImageMatrix(this.matrix);
        invalidate();
        this.mode = 0;
    }

    public void setMaxZoom(float f) {
        this.maxScale = f;
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public TouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mode = 0;
        this.last = new PointF();
        this.start = new PointF();
        this.minScale = 1.0f;
        this.maxScale = 2.0f;
        this.saveScale = 1.0f;
        sharedConstructing(context);
    }
}
