package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.it5;
import defpackage.jjh;
import defpackage.jq9;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.qy;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.wja;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class ClockHandView extends View {
    public static final int n1 = 200;
    public final int C;
    public boolean F;
    public final List<c> H;
    public final int L;
    public final float M;
    public final Paint N;
    public final RectF Q;
    public final int a;
    public final TimeInterpolator b;
    public final ValueAnimator c;
    public boolean d;
    public float e;
    public float f;

    @v1d
    public final int g1;
    public float h1;
    public boolean i1;
    public b j1;
    public double k1;
    public int l1;
    public boolean m;
    public int m1;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface b {
        void onActionUp(@it5(from = 0.0d, to = 360.0d) float f, boolean z);
    }

    public interface c {
        void onRotate(@it5(from = 0.0d, to = 360.0d) float f, boolean z);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }

    private void adjustLevel(float f, float f2) {
        this.m1 = jq9.dist((float) (getWidth() / 2), (float) (getHeight() / 2), f, f2) > ((float) getLeveledCircleRadius(2)) + jjh.dpToPx(getContext(), 12) ? 1 : 2;
    }

    private void drawSelector(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int leveledCircleRadius = getLeveledCircleRadius(this.m1);
        float f = width;
        float f2 = leveledCircleRadius;
        float fCos = (((float) Math.cos(this.k1)) * f2) + f;
        float f3 = height;
        float fSin = (f2 * ((float) Math.sin(this.k1))) + f3;
        this.N.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.L, this.N);
        double dSin = Math.sin(this.k1);
        double dCos = Math.cos(this.k1);
        double d = leveledCircleRadius - this.L;
        this.N.setStrokeWidth(this.g1);
        canvas.drawLine(f, f3, width + ((int) (dCos * d)), height + ((int) (d * dSin)), this.N);
        canvas.drawCircle(f, f3, this.M, this.N);
    }

    private int getDegreesFromXY(float f, float f2) {
        int degrees = (int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)));
        int i = degrees + 90;
        return i < 0 ? degrees + 450 : i;
    }

    @a64
    private int getLeveledCircleRadius(int i) {
        return i == 2 ? Math.round(this.l1 * 0.66f) : this.l1;
    }

    private Pair<Float, Float> getValuesForAnimation(float f) {
        float handRotation = getHandRotation();
        if (Math.abs(handRotation - f) > 180.0f) {
            if (handRotation > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (handRotation < 180.0f && f > 180.0f) {
                handRotation += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(handRotation), Float.valueOf(f));
    }

    private boolean handleTouchInput(float f, float f2, boolean z, boolean z2, boolean z3) {
        float degreesFromXY = getDegreesFromXY(f, f2);
        boolean z4 = false;
        boolean z5 = getHandRotation() != degreesFromXY;
        if (z2 && z5) {
            return true;
        }
        if (!z5 && !z) {
            return false;
        }
        if (z3 && this.d) {
            z4 = true;
        }
        setHandRotation(degreesFromXY, z4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHandRotation$0(ValueAnimator valueAnimator) {
        setHandRotationInternal(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void setHandRotationInternal(@it5(from = 0.0d, to = 360.0d) float f, boolean z) {
        float f2 = f % 360.0f;
        this.h1 = f2;
        this.k1 = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float leveledCircleRadius = getLeveledCircleRadius(this.m1);
        float fCos = width + (((float) Math.cos(this.k1)) * leveledCircleRadius);
        float fSin = height + (leveledCircleRadius * ((float) Math.sin(this.k1)));
        RectF rectF = this.Q;
        int i = this.L;
        rectF.set(fCos - i, fSin - i, fCos + i, fSin + i);
        Iterator<c> it = this.H.iterator();
        while (it.hasNext()) {
            it.next().onRotate(f2, z);
        }
        invalidate();
    }

    public void addOnRotateListener(c cVar) {
        this.H.add(cVar);
    }

    public int b() {
        return this.m1;
    }

    public void c(int i) {
        this.m1 = i;
        invalidate();
    }

    public void d(boolean z) {
        if (this.F && !z) {
            this.m1 = 1;
        }
        this.F = z;
        invalidate();
    }

    public RectF getCurrentSelectorBox() {
        return this.Q;
    }

    @it5(from = 0.0d, to = 360.0d)
    public float getHandRotation() {
        return this.h1;
    }

    public int getSelectorRadius() {
        return this.L;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawSelector(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c.isRunning()) {
            return;
        }
        setHandRotation(getHandRotation());
    }

    @Override // android.view.View
    @nrf({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        b bVar;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            this.e = x;
            this.f = y;
            this.m = true;
            this.i1 = false;
            z = false;
            z2 = false;
            z3 = true;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i = (int) (x - this.e);
            int i2 = (int) (y - this.f);
            this.m = (i * i) + (i2 * i2) > this.C;
            boolean z4 = this.i1;
            z = actionMasked == 1;
            if (this.F) {
                adjustLevel(x, y);
            }
            z3 = false;
            z2 = z4;
        } else {
            z = false;
            z2 = false;
            z3 = false;
        }
        boolean zHandleTouchInput = handleTouchInput(x, y, z2, z3, z) | this.i1;
        this.i1 = zHandleTouchInput;
        if (zHandleTouchInput && z && (bVar = this.j1) != null) {
            bVar.onActionUp(getDegreesFromXY(x, y), this.m);
        }
        return true;
    }

    public void setAnimateOnTouchUp(boolean z) {
        this.d = z;
    }

    public void setCircleRadius(@a64 int i) {
        this.l1 = i;
        invalidate();
    }

    public void setHandRotation(@it5(from = 0.0d, to = 360.0d) float f) {
        setHandRotation(f, false);
    }

    public void setOnActionUpListener(b bVar) {
        this.j1 = bVar;
    }

    public ClockHandView(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    public void setHandRotation(@it5(from = 0.0d, to = 360.0d) float f, boolean z) {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            setHandRotationInternal(f, false);
            return;
        }
        Pair<Float, Float> valuesForAnimation = getValuesForAnimation(f);
        this.c.setFloatValues(((Float) valuesForAnimation.first).floatValue(), ((Float) valuesForAnimation.second).floatValue());
        this.c.setDuration(this.a);
        this.c.setInterpolator(this.b);
        this.c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.a.lambda$setHandRotation$0(valueAnimator2);
            }
        });
        this.c.addListener(new a());
        this.c.start();
    }

    public ClockHandView(Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new ValueAnimator();
        this.H = new ArrayList();
        Paint paint = new Paint();
        this.N = paint;
        this.Q = new RectF();
        this.m1 = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ClockHandView, i, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.a = wja.resolveThemeDuration(context, R.attr.motionDurationLong2, 200);
        this.b = wja.resolveThemeInterpolator(context, R.attr.motionEasingEmphasizedInterpolator, qy.b);
        this.l1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClockHandView_materialCircleRadius, 0);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.g1 = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.M = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        setHandRotation(0.0f);
        this.C = ViewConfiguration.get(context).getScaledTouchSlop();
        vfh.setImportantForAccessibility(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
