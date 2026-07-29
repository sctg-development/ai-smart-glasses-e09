package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes4.dex */
public class cec implements View.OnTouchListener, View.OnLayoutChangeListener {
    public static final int A1 = 1;
    public static final int B1 = 2;
    public static final int C1 = -1;
    public static final int D1 = 0;
    public static final int E1 = 1;
    public static final int F1 = 2;
    public static int G1 = 1;
    public static float u1 = 3.0f;
    public static float v1 = 1.75f;
    public static float w1 = 1.0f;
    public static int x1 = 200;
    public static final int y1 = -1;
    public static final int z1 = 0;
    public ImageView C;
    public GestureDetector F;
    public lc3 H;
    public vmb Y;
    public enb Z;
    public ymb g1;
    public eob h1;
    public View.OnClickListener i1;
    public View.OnLongClickListener j1;
    public rnb k1;
    public unb l1;
    public dob m1;
    public f n1;
    public float q1;
    public Interpolator a = new AccelerateDecelerateInterpolator();
    public int b = x1;
    public float c = w1;
    public float d = v1;
    public float e = u1;
    public boolean f = true;
    public boolean m = false;
    public final Matrix L = new Matrix();
    public final Matrix M = new Matrix();
    public final Matrix N = new Matrix();
    public final RectF Q = new RectF();
    public final float[] X = new float[9];
    public int o1 = 2;
    public int p1 = 2;
    public boolean r1 = true;
    public ImageView.ScaleType s1 = ImageView.ScaleType.FIT_CENTER;
    public ylb t1 = new a();

    public class a implements ylb {
        public a() {
        }

        @Override // defpackage.ylb
        public void onDrag(float f, float f2) {
            if (cec.this.H.isScaling()) {
                return;
            }
            if (cec.this.m1 != null) {
                cec.this.m1.onDrag(f, f2);
            }
            cec.this.N.postTranslate(f, f2);
            cec.this.checkAndDisplayMatrix();
            ViewParent parent = cec.this.C.getParent();
            if (!cec.this.f || cec.this.H.isScaling() || cec.this.m) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((cec.this.o1 == 2 || ((cec.this.o1 == 0 && f >= 1.0f) || ((cec.this.o1 == 1 && f <= -1.0f) || ((cec.this.p1 == 0 && f2 >= 1.0f) || (cec.this.p1 == 1 && f2 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // defpackage.ylb
        public void onFling(float f, float f2, float f3, float f4) {
            cec cecVar = cec.this;
            cecVar.n1 = cecVar.new f(cecVar.C.getContext());
            f fVar = cec.this.n1;
            cec cecVar2 = cec.this;
            int imageViewWidth = cecVar2.getImageViewWidth(cecVar2.C);
            cec cecVar3 = cec.this;
            fVar.fling(imageViewWidth, cecVar3.getImageViewHeight(cecVar3.C), (int) f3, (int) f4);
            cec.this.C.post(cec.this.n1);
        }

        @Override // defpackage.ylb
        public void onScale(float f, float f2, float f3) {
            if (cec.this.getScale() < cec.this.e || f < 1.0f) {
                if (cec.this.k1 != null) {
                    cec.this.k1.onScaleChange(f, f2, f3);
                }
                cec.this.N.postScale(f, f, f2, f3);
                cec.this.checkAndDisplayMatrix();
            }
        }
    }

    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (cec.this.l1 == null || cec.this.getScale() > cec.w1 || motionEvent.getPointerCount() > cec.G1 || motionEvent2.getPointerCount() > cec.G1) {
                return false;
            }
            return cec.this.l1.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (cec.this.j1 != null) {
                cec.this.j1.onLongClick(cec.this.C);
            }
        }
    }

    public class c implements GestureDetector.OnDoubleTapListener {
        public c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float scale = cec.this.getScale();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (scale < cec.this.getMediumScale()) {
                    cec cecVar = cec.this;
                    cecVar.setScale(cecVar.getMediumScale(), x, y, true);
                } else if (scale < cec.this.getMediumScale() || scale >= cec.this.getMaximumScale()) {
                    cec cecVar2 = cec.this;
                    cecVar2.setScale(cecVar2.getMinimumScale(), x, y, true);
                } else {
                    cec cecVar3 = cec.this;
                    cecVar3.setScale(cecVar3.getMaximumScale(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (cec.this.i1 != null) {
                cec.this.i1.onClick(cec.this.C);
            }
            RectF displayRect = cec.this.getDisplayRect();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (cec.this.h1 != null) {
                cec.this.h1.onViewTap(cec.this.C, x, y);
            }
            if (displayRect == null) {
                return false;
            }
            if (!displayRect.contains(x, y)) {
                if (cec.this.g1 == null) {
                    return false;
                }
                cec.this.g1.onOutsidePhotoTap(cec.this.C);
                return false;
            }
            float fWidth = (x - displayRect.left) / displayRect.width();
            float fHeight = (y - displayRect.top) / displayRect.height();
            if (cec.this.Z == null) {
                return true;
            }
            cec.this.Z.onPhotoTap(cec.this.C, fWidth, fHeight);
            return true;
        }
    }

    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class e implements Runnable {
        public final float a;
        public final float b;
        public final long c = System.currentTimeMillis();
        public final float d;
        public final float e;

        public e(float f, float f2, float f3, float f4) {
            this.a = f3;
            this.b = f4;
            this.d = f;
            this.e = f2;
        }

        private float interpolate() {
            return cec.this.a.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.c) * 1.0f) / cec.this.b));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fInterpolate = interpolate();
            float f = this.d;
            cec.this.t1.onScale((f + ((this.e - f) * fInterpolate)) / cec.this.getScale(), this.a, this.b);
            if (fInterpolate < 1.0f) {
                zd2.postOnAnimation(cec.this.C, this);
            }
        }
    }

    public class f implements Runnable {
        public final OverScroller a;
        public int b;
        public int c;

        public f(Context context) {
            this.a = new OverScroller(context);
        }

        public void cancelFling() {
            this.a.forceFinished(true);
        }

        public void fling(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF displayRect = cec.this.getDisplayRect();
            if (displayRect == null) {
                return;
            }
            int iRound3 = Math.round(-displayRect.left);
            float f = i;
            if (f < displayRect.width()) {
                iRound = Math.round(displayRect.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-displayRect.top);
            float f2 = i2;
            if (f2 < displayRect.height()) {
                iRound2 = Math.round(displayRect.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.b = iRound3;
            this.c = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.a.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.a.isFinished() && this.a.computeScrollOffset()) {
                int currX = this.a.getCurrX();
                int currY = this.a.getCurrY();
                cec.this.N.postTranslate(this.b - currX, this.c - currY);
                cec.this.checkAndDisplayMatrix();
                this.b = currX;
                this.c = currY;
                zd2.postOnAnimation(cec.this.C, this);
            }
        }
    }

    public cec(ImageView imageView) {
        this.C = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.q1 = 0.0f;
        this.H = new lc3(imageView.getContext(), this.t1);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.F = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    private void cancelFling() {
        f fVar = this.n1;
        if (fVar != null) {
            fVar.cancelFling();
            this.n1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndDisplayMatrix() {
        if (checkMatrixBounds()) {
            setImageViewMatrix(getDrawMatrix());
        }
    }

    private boolean checkMatrixBounds() {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF displayRect = getDisplayRect(getDrawMatrix());
        if (displayRect == null) {
            return false;
        }
        float fHeight = displayRect.height();
        float fWidth = displayRect.width();
        float imageViewHeight = getImageViewHeight(this.C);
        float f7 = 0.0f;
        if (fHeight <= imageViewHeight) {
            int i = d.a[this.s1.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f5 = (imageViewHeight - fHeight) / 2.0f;
                    f6 = displayRect.top;
                } else {
                    f5 = imageViewHeight - fHeight;
                    f6 = displayRect.top;
                }
                f2 = f5 - f6;
            } else {
                f2 = -displayRect.top;
            }
            this.p1 = 2;
        } else {
            float f8 = displayRect.top;
            if (f8 > 0.0f) {
                this.p1 = 0;
                f2 = -f8;
            } else {
                float f9 = displayRect.bottom;
                if (f9 < imageViewHeight) {
                    this.p1 = 1;
                    f2 = imageViewHeight - f9;
                } else {
                    this.p1 = -1;
                    f2 = 0.0f;
                }
            }
        }
        float imageViewWidth = getImageViewWidth(this.C);
        if (fWidth <= imageViewWidth) {
            int i2 = d.a[this.s1.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f3 = (imageViewWidth - fWidth) / 2.0f;
                    f4 = displayRect.left;
                } else {
                    f3 = imageViewWidth - fWidth;
                    f4 = displayRect.left;
                }
                f7 = f3 - f4;
            } else {
                f7 = -displayRect.left;
            }
            this.o1 = 2;
        } else {
            float f10 = displayRect.left;
            if (f10 > 0.0f) {
                this.o1 = 0;
                f7 = -f10;
            } else {
                float f11 = displayRect.right;
                if (f11 < imageViewWidth) {
                    f7 = imageViewWidth - f11;
                    this.o1 = 1;
                } else {
                    this.o1 = -1;
                }
            }
        }
        this.N.postTranslate(f7, f2);
        return true;
    }

    private Matrix getDrawMatrix() {
        this.M.set(this.L);
        this.M.postConcat(this.N);
        return this.M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getImageViewHeight(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getImageViewWidth(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    private float getValue(Matrix matrix, int i) {
        matrix.getValues(this.X);
        return this.X[i];
    }

    private void resetMatrix() {
        this.N.reset();
        setRotationBy(this.q1);
        setImageViewMatrix(getDrawMatrix());
        checkMatrixBounds();
    }

    private void setImageViewMatrix(Matrix matrix) {
        RectF displayRect;
        this.C.setImageMatrix(matrix);
        if (this.Y == null || (displayRect = getDisplayRect(matrix)) == null) {
            return;
        }
        this.Y.onMatrixChanged(displayRect);
    }

    private void updateBaseMatrix(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float imageViewWidth = getImageViewWidth(this.C);
        float imageViewHeight = getImageViewHeight(this.C);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.L.reset();
        float f2 = intrinsicWidth;
        float f3 = imageViewWidth / f2;
        float f4 = intrinsicHeight;
        float f5 = imageViewHeight / f4;
        ImageView.ScaleType scaleType = this.s1;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.L.postTranslate((imageViewWidth - f2) / 2.0f, (imageViewHeight - f4) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f3, f5);
            this.L.postScale(fMax, fMax);
            this.L.postTranslate((imageViewWidth - (f2 * fMax)) / 2.0f, (imageViewHeight - (f4 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f3, f5));
            this.L.postScale(fMin, fMin);
            this.L.postTranslate((imageViewWidth - (f2 * fMin)) / 2.0f, (imageViewHeight - (f4 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
            RectF rectF2 = new RectF(0.0f, 0.0f, imageViewWidth, imageViewHeight);
            if (((int) this.q1) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f4, f2);
            }
            int i = d.a[this.s1.ordinal()];
            if (i == 1) {
                this.L.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i == 2) {
                this.L.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i == 3) {
                this.L.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i == 4) {
                this.L.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        resetMatrix();
    }

    public void getDisplayMatrix(Matrix matrix) {
        matrix.set(getDrawMatrix());
    }

    public RectF getDisplayRect() {
        checkMatrixBounds();
        return getDisplayRect(getDrawMatrix());
    }

    public Matrix getImageMatrix() {
        return this.M;
    }

    public float getMaximumScale() {
        return this.e;
    }

    public float getMediumScale() {
        return this.d;
    }

    public float getMinimumScale() {
        return this.c;
    }

    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(getValue(this.N, 0), 2.0d)) + ((float) Math.pow(getValue(this.N, 3), 2.0d)));
    }

    public ImageView.ScaleType getScaleType() {
        return this.s1;
    }

    public void getSuppMatrix(Matrix matrix) {
        matrix.set(this.N);
    }

    @Deprecated
    public boolean isZoomEnabled() {
        return this.r1;
    }

    public boolean isZoomable() {
        return this.r1;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        updateBaseMatrix(this.C.getDrawable());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        lc3 lc3Var;
        boolean z2;
        GestureDetector gestureDetector;
        boolean zIsScaling;
        boolean zIsDragging;
        boolean z3;
        boolean z4;
        RectF displayRect;
        boolean z5 = false;
        if (!this.r1 || !a9h.c((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (getScale() < this.c) {
                    RectF displayRect2 = getDisplayRect();
                    if (displayRect2 != null) {
                        view.post(new e(getScale(), this.c, displayRect2.centerX(), displayRect2.centerY()));
                        z = true;
                    }
                } else if (getScale() > this.e && (displayRect = getDisplayRect()) != null) {
                    view.post(new e(getScale(), this.e, displayRect.centerX(), displayRect.centerY()));
                    z = true;
                }
            }
            lc3Var = this.H;
            if (lc3Var != null) {
                zIsScaling = lc3Var.isScaling();
                zIsDragging = this.H.isDragging();
                boolean zOnTouchEvent = this.H.onTouchEvent(motionEvent);
                if (!zIsScaling || this.H.isScaling()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!zIsDragging || this.H.isDragging()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z3 && z4) {
                    z5 = true;
                }
                this.m = z5;
                z2 = zOnTouchEvent;
            } else {
                z2 = z;
            }
            gestureDetector = this.F;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        cancelFling();
        z = false;
        lc3Var = this.H;
        if (lc3Var != null) {
            zIsScaling = lc3Var.isScaling();
            zIsDragging = this.H.isDragging();
            boolean zOnTouchEvent2 = this.H.onTouchEvent(motionEvent);
            if (zIsScaling) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (zIsDragging) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z3) {
                z5 = true;
            }
            this.m = z5;
            z2 = zOnTouchEvent2;
        } else {
            z2 = z;
        }
        gestureDetector = this.F;
        return gestureDetector == null ? z2 : z2;
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f = z;
    }

    public void setBaseRotation(float f2) {
        this.q1 = f2 % 360.0f;
        update();
        setRotationBy(this.q1);
        checkAndDisplayMatrix();
    }

    public boolean setDisplayMatrix(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        if (this.C.getDrawable() == null) {
            return false;
        }
        this.N.set(matrix);
        checkAndDisplayMatrix();
        return true;
    }

    public void setMaximumScale(float f2) {
        a9h.a(this.c, this.d, f2);
        this.e = f2;
    }

    public void setMediumScale(float f2) {
        a9h.a(this.c, f2, this.e);
        this.d = f2;
    }

    public void setMinimumScale(float f2) {
        a9h.a(f2, this.d, this.e);
        this.c = f2;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.i1 = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.F.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.j1 = onLongClickListener;
    }

    public void setOnMatrixChangeListener(vmb vmbVar) {
        this.Y = vmbVar;
    }

    public void setOnOutsidePhotoTapListener(ymb ymbVar) {
        this.g1 = ymbVar;
    }

    public void setOnPhotoTapListener(enb enbVar) {
        this.Z = enbVar;
    }

    public void setOnScaleChangeListener(rnb rnbVar) {
        this.k1 = rnbVar;
    }

    public void setOnSingleFlingListener(unb unbVar) {
        this.l1 = unbVar;
    }

    public void setOnViewDragListener(dob dobVar) {
        this.m1 = dobVar;
    }

    public void setOnViewTapListener(eob eobVar) {
        this.h1 = eobVar;
    }

    public void setRotationBy(float f2) {
        this.N.postRotate(f2 % 360.0f);
        checkAndDisplayMatrix();
    }

    public void setRotationTo(float f2) {
        this.N.setRotate(f2 % 360.0f);
        checkAndDisplayMatrix();
    }

    public void setScale(float f2) {
        setScale(f2, false);
    }

    public void setScaleLevels(float f2, float f3, float f4) {
        a9h.a(f2, f3, f4);
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!a9h.d(scaleType) || scaleType == this.s1) {
            return;
        }
        this.s1 = scaleType;
        update();
    }

    public void setZoomInterpolator(Interpolator interpolator) {
        this.a = interpolator;
    }

    public void setZoomTransitionDuration(int i) {
        this.b = i;
    }

    public void setZoomable(boolean z) {
        this.r1 = z;
        update();
    }

    public void update() {
        if (this.r1) {
            updateBaseMatrix(this.C.getDrawable());
        } else {
            resetMatrix();
        }
    }

    public void setScale(float f2, boolean z) {
        setScale(f2, this.C.getRight() / 2, this.C.getBottom() / 2, z);
    }

    private RectF getDisplayRect(Matrix matrix) {
        Drawable drawable = this.C.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.Q.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.Q);
        return this.Q;
    }

    public void setScale(float f2, float f3, float f4, boolean z) {
        if (f2 < this.c || f2 > this.e) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.C.post(new e(getScale(), f2, f3, f4));
        } else {
            this.N.setScale(f2, f2, f3, f4);
            checkAndDisplayMatrix();
        }
    }
}
