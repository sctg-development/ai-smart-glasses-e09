package androidx.media3.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import defpackage.f4h;
import defpackage.ij1;
import defpackage.l1b;
import defpackage.m92;
import defpackage.r80;
import defpackage.smd;
import defpackage.x8h;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class DefaultTimeBar extends View implements g {
    public static final int H1 = 4;
    public static final int I1 = 26;
    public static final int J1 = 4;
    public static final int K1 = 12;
    public static final int L1 = 0;
    public static final int M1 = 16;
    public static final int N1 = -1;
    public static final int O1 = 872415231;
    public static final int P1 = -855638017;
    public static final int Q1 = -1;
    public static final int R1 = -1291845888;
    public static final int S1 = 872414976;
    public static final int T1 = 0;
    public static final int U1 = 1;
    public static final int V1 = -50;
    public static final int W1 = 3;
    public static final long X1 = 1000;
    public static final int Y1 = 20;
    public static final float Z1 = 1.0f;
    public static final float a2 = 0.0f;
    public static final String b2 = "android.widget.SeekBar";
    public long A1;
    public long B1;
    public final Paint C;
    public long C1;
    public long D1;
    public int E1;
    public final Paint F;

    @l1b
    public long[] F1;

    @l1b
    public boolean[] G1;
    public final Paint H;

    @l1b
    public final Drawable L;
    public final int M;
    public final int N;
    public final int Q;
    public final Rect a;
    public final Rect b;
    public final Rect c;
    public final Rect d;
    public final Paint e;
    public final Paint f;
    public final int g1;
    public final int h1;
    public final int i1;
    public final int j1;
    public final int k1;
    public final int l1;
    public final Paint m;
    public final StringBuilder m1;
    public final Formatter n1;
    public final Runnable o1;
    public final CopyOnWriteArraySet<g.a> p1;
    public final Point q1;
    public final float r1;
    public int s1;
    public long t1;
    public int u1;
    public Rect v1;
    public ValueAnimator w1;
    public float x1;
    public boolean y1;
    public boolean z1;

    public DefaultTimeBar(Context context) {
        this(context, null);
    }

    private static int dpToPx(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    private void drawPlayhead(Canvas canvas) {
        int i;
        if (this.B1 <= 0) {
            return;
        }
        Rect rect = this.d;
        int iConstrainValue = x8h.constrainValue(rect.right, rect.left, this.b.right);
        int iCenterY = this.d.centerY();
        Drawable drawable = this.L;
        if (drawable == null) {
            if (this.z1 || isFocused()) {
                i = this.j1;
            } else {
                i = isEnabled() ? this.h1 : this.i1;
            }
            canvas.drawCircle(iConstrainValue, iCenterY, (int) ((i * this.x1) / 2.0f), this.H);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.x1)) / 2;
        int intrinsicHeight = ((int) (this.L.getIntrinsicHeight() * this.x1)) / 2;
        this.L.setBounds(iConstrainValue - intrinsicWidth, iCenterY - intrinsicHeight, iConstrainValue + intrinsicWidth, iCenterY + intrinsicHeight);
        this.L.draw(canvas);
    }

    private void drawTimeBar(Canvas canvas) {
        int iHeight = this.b.height();
        int iCenterY = this.b.centerY() - (iHeight / 2);
        int i = iHeight + iCenterY;
        if (this.B1 <= 0) {
            Rect rect = this.b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i, this.m);
            return;
        }
        Rect rect2 = this.c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int iMax = Math.max(Math.max(this.b.left, i3), this.d.right);
        int i4 = this.b.right;
        if (iMax < i4) {
            canvas.drawRect(iMax, iCenterY, i4, i, this.m);
        }
        int iMax2 = Math.max(i2, this.d.right);
        if (i3 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i3, i, this.f);
        }
        if (this.d.width() > 0) {
            Rect rect3 = this.d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i, this.e);
        }
        if (this.E1 == 0) {
            return;
        }
        long[] jArr = (long[]) r80.checkNotNull(this.F1);
        boolean[] zArr = (boolean[]) r80.checkNotNull(this.G1);
        int i5 = this.g1 / 2;
        for (int i6 = 0; i6 < this.E1; i6++) {
            int iWidth = ((int) ((((long) this.b.width()) * x8h.constrainValue(jArr[i6], 0L, this.B1)) / this.B1)) - i5;
            Rect rect4 = this.b;
            int iMin = rect4.left + Math.min(rect4.width() - this.g1, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.g1, i, zArr[i6] ? this.F : this.C);
        }
    }

    private long getPositionIncrement() {
        long j = this.t1;
        if (j != ij1.b) {
            return j;
        }
        long j2 = this.B1;
        if (j2 == ij1.b) {
            return 0L;
        }
        return j2 / ((long) this.s1);
    }

    private String getProgressText() {
        return x8h.getStringForTime(this.m1, this.n1, this.C1);
    }

    private long getScrubberPosition() {
        if (this.b.width() <= 0 || this.B1 == ij1.b) {
            return 0L;
        }
        return (((long) this.d.width()) * this.B1) / ((long) this.b.width());
    }

    private boolean isInSeekBar(float f, float f2) {
        return this.a.contains((int) f, (int) f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        stopScrubbing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(ValueAnimator valueAnimator) {
        this.x1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.a);
    }

    private void positionScrubber(float f) {
        Rect rect = this.d;
        Rect rect2 = this.b;
        rect.right = x8h.constrainValue((int) f, rect2.left, rect2.right);
    }

    private static int pxToDp(float f, int i) {
        return (int) (i / f);
    }

    private Point resolveRelativeTouchPosition(MotionEvent motionEvent) {
        this.q1.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.q1;
    }

    private boolean scrubIncrementally(long j) {
        long j2 = this.B1;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.z1 ? this.A1 : this.C1;
        long jConstrainValue = x8h.constrainValue(j3 + j, 0L, j2);
        if (jConstrainValue == j3) {
            return false;
        }
        if (this.z1) {
            updateScrubbing(jConstrainValue);
        } else {
            startScrubbing(jConstrainValue);
        }
        update();
        return true;
    }

    private boolean setDrawableLayoutDirection(Drawable drawable) {
        return setDrawableLayoutDirection(drawable, getLayoutDirection());
    }

    @smd(29)
    private void setSystemGestureExclusionRectsV29(int i, int i2) {
        Rect rect = this.v1;
        if (rect != null && rect.width() == i && this.v1.height() == i2) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i, i2);
        this.v1 = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private void startScrubbing(long j) {
        this.A1 = j;
        this.z1 = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<g.a> it = this.p1.iterator();
        while (it.hasNext()) {
            it.next().onScrubStart(this, j);
        }
    }

    private void stopScrubbing(boolean z) {
        removeCallbacks(this.o1);
        this.z1 = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<g.a> it = this.p1.iterator();
        while (it.hasNext()) {
            it.next().onScrubStop(this, this.A1, z);
        }
    }

    private void update() {
        this.c.set(this.b);
        this.d.set(this.b);
        long j = this.z1 ? this.A1 : this.C1;
        if (this.B1 > 0) {
            int iWidth = (int) ((((long) this.b.width()) * this.D1) / this.B1);
            Rect rect = this.c;
            Rect rect2 = this.b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.b.width()) * j) / this.B1);
            Rect rect3 = this.d;
            Rect rect4 = this.b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.c;
            int i = this.b.left;
            rect5.right = i;
            this.d.right = i;
        }
        invalidate(this.a);
    }

    private void updateDrawableState() {
        Drawable drawable = this.L;
        if (drawable != null && drawable.isStateful() && this.L.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void updateScrubbing(long j) {
        if (this.A1 == j) {
            return;
        }
        this.A1 = j;
        Iterator<g.a> it = this.p1.iterator();
        while (it.hasNext()) {
            it.next().onScrubMove(this, j);
        }
    }

    @Override // androidx.media3.ui.g
    public void addListener(g.a aVar) {
        r80.checkNotNull(aVar);
        this.p1.add(aVar);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        updateDrawableState();
    }

    @Override // androidx.media3.ui.g
    public long getPreferredUpdateDelay() {
        int iPxToDp = pxToDp(this.r1, this.b.width());
        if (iPxToDp != 0) {
            long j = this.B1;
            if (j != 0 && j != ij1.b) {
                return j / ((long) iPxToDp);
            }
        }
        return Long.MAX_VALUE;
    }

    public void hideScrubber(boolean z) {
        if (this.w1.isStarted()) {
            this.w1.cancel();
        }
        this.y1 = z;
        this.x1 = 0.0f;
        invalidate(this.a);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.L;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        drawTimeBar(canvas);
        drawPlayhead(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, @l1b Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.z1 || z) {
            return;
        }
        stopScrubbing(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.B1 <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i != 66) {
                switch (i) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (scrubIncrementally(positionIncrement)) {
                            removeCallbacks(this.o1);
                            postDelayed(this.o1, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (scrubIncrementally(positionIncrement)) {
                            removeCallbacks(this.o1);
                            postDelayed(this.o1, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.z1) {
                            stopScrubbing(false);
                            return true;
                        }
                        break;
                }
            } else if (this.z1) {
                stopScrubbing(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingBottom;
        int iMax;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i5 - getPaddingRight();
        int i7 = this.y1 ? 0 : this.k1;
        if (this.Q == 1) {
            paddingBottom = (i6 - getPaddingBottom()) - this.N;
            int paddingBottom2 = i6 - getPaddingBottom();
            int i8 = this.M;
            iMax = (paddingBottom2 - i8) - Math.max(i7 - (i8 / 2), 0);
        } else {
            paddingBottom = (i6 - this.N) / 2;
            iMax = (i6 - this.M) / 2;
        }
        this.a.set(paddingLeft, paddingBottom, paddingRight, this.N + paddingBottom);
        Rect rect = this.b;
        Rect rect2 = this.a;
        rect.set(rect2.left + i7, iMax, rect2.right - i7, this.M + iMax);
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRectsV29(i5, i6);
        }
        update();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.N;
        } else if (mode != 1073741824) {
            size = Math.min(this.N, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        updateDrawableState();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.L;
        if (drawable == null || !setDrawableLayoutDirection(drawable, i)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.B1 > 0) {
            Point pointResolveRelativeTouchPosition = resolveRelativeTouchPosition(motionEvent);
            int i = pointResolveRelativeTouchPosition.x;
            int i2 = pointResolveRelativeTouchPosition.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f = i;
                if (isInSeekBar(f, i2)) {
                    positionScrubber(f);
                    startScrubbing(getScrubberPosition());
                    update();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.z1) {
                    stopScrubbing(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.z1) {
                        stopScrubbing(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.z1) {
                if (i2 < this.l1) {
                    int i3 = this.u1;
                    positionScrubber(i3 + ((i - i3) / 3));
                } else {
                    this.u1 = i;
                    positionScrubber(i);
                }
                updateScrubbing(getScrubberPosition());
                update();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, @l1b Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.B1 <= 0) {
            return false;
        }
        if (i == 8192) {
            if (scrubIncrementally(-getPositionIncrement())) {
                stopScrubbing(false);
            }
        } else {
            if (i != 4096) {
                return false;
            }
            if (scrubIncrementally(getPositionIncrement())) {
                stopScrubbing(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    @Override // androidx.media3.ui.g
    public void removeListener(g.a aVar) {
        this.p1.remove(aVar);
    }

    @Override // androidx.media3.ui.g
    public void setAdGroupTimesMs(@l1b long[] jArr, @l1b boolean[] zArr, int i) {
        r80.checkArgument(i == 0 || !(jArr == null || zArr == null));
        this.E1 = i;
        this.F1 = jArr;
        this.G1 = zArr;
        update();
    }

    public void setAdMarkerColor(@m92 int i) {
        this.C.setColor(i);
        invalidate(this.a);
    }

    public void setBufferedColor(@m92 int i) {
        this.f.setColor(i);
        invalidate(this.a);
    }

    @Override // androidx.media3.ui.g
    public void setBufferedPosition(long j) {
        if (this.D1 == j) {
            return;
        }
        this.D1 = j;
        update();
    }

    @Override // androidx.media3.ui.g
    public void setDuration(long j) {
        if (this.B1 == j) {
            return;
        }
        this.B1 = j;
        if (this.z1 && j == ij1.b) {
            stopScrubbing(true);
        }
        update();
    }

    @Override // android.view.View, androidx.media3.ui.g
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.z1 || z) {
            return;
        }
        stopScrubbing(true);
    }

    @Override // androidx.media3.ui.g
    public void setKeyCountIncrement(int i) {
        r80.checkArgument(i > 0);
        this.s1 = i;
        this.t1 = ij1.b;
    }

    @Override // androidx.media3.ui.g
    public void setKeyTimeIncrement(long j) {
        r80.checkArgument(j > 0);
        this.s1 = -1;
        this.t1 = j;
    }

    public void setPlayedAdMarkerColor(@m92 int i) {
        this.F.setColor(i);
        invalidate(this.a);
    }

    public void setPlayedColor(@m92 int i) {
        this.e.setColor(i);
        invalidate(this.a);
    }

    @Override // androidx.media3.ui.g
    public void setPosition(long j) {
        if (this.C1 == j) {
            return;
        }
        this.C1 = j;
        setContentDescription(getProgressText());
        update();
    }

    public void setScrubberColor(@m92 int i) {
        this.H.setColor(i);
        invalidate(this.a);
    }

    public void setUnplayedColor(@m92 int i) {
        this.m.setColor(i);
        invalidate(this.a);
    }

    public void showScrubber() {
        if (this.w1.isStarted()) {
            this.w1.cancel();
        }
        this.y1 = false;
        this.x1 = 1.0f;
        invalidate(this.a);
    }

    public DefaultTimeBar(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static boolean setDrawableLayoutDirection(Drawable drawable, int i) {
        return drawable.setLayoutDirection(i);
    }

    public DefaultTimeBar(Context context, @l1b AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public DefaultTimeBar(Context context, @l1b AttributeSet attributeSet, int i, @l1b AttributeSet attributeSet2) {
        this(context, attributeSet, i, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context, @l1b AttributeSet attributeSet, int i, @l1b AttributeSet attributeSet2, int i2) {
        super(context, attributeSet, i);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new Rect();
        this.d = new Rect();
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        Paint paint3 = new Paint();
        this.m = paint3;
        Paint paint4 = new Paint();
        this.C = paint4;
        Paint paint5 = new Paint();
        this.F = paint5;
        Paint paint6 = new Paint();
        this.H = paint6;
        paint6.setAntiAlias(true);
        this.p1 = new CopyOnWriteArraySet<>();
        this.q1 = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.r1 = f;
        this.l1 = dpToPx(f, -50);
        int iDpToPx = dpToPx(f, 4);
        int iDpToPx2 = dpToPx(f, 26);
        int iDpToPx3 = dpToPx(f, 4);
        int iDpToPx4 = dpToPx(f, 12);
        int iDpToPx5 = dpToPx(f, 0);
        int iDpToPx6 = dpToPx(f, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R.styleable.DefaultTimeBar, i, i2);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.DefaultTimeBar_scrubber_drawable);
                this.L = drawable;
                if (drawable != null) {
                    setDrawableLayoutDirection(drawable);
                    iDpToPx2 = Math.max(drawable.getMinimumHeight(), iDpToPx2);
                }
                this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_bar_height, iDpToPx);
                this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_touch_target_height, iDpToPx2);
                this.Q = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_bar_gravity, 0);
                this.g1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_ad_marker_width, iDpToPx3);
                this.h1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_enabled_size, iDpToPx4);
                this.i1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_disabled_size, iDpToPx5);
                this.j1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_dragged_size, iDpToPx6);
                int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_played_color, -1);
                int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_scrubber_color, -1);
                int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_buffered_color, -855638017);
                int i6 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_unplayed_color, 872415231);
                int i7 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i8 = typedArrayObtainStyledAttributes.getInt(R.styleable.DefaultTimeBar_played_ad_marker_color, 872414976);
                paint.setColor(i3);
                paint6.setColor(i4);
                paint2.setColor(i5);
                paint3.setColor(i6);
                paint4.setColor(i7);
                paint5.setColor(i8);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.M = iDpToPx;
            this.N = iDpToPx2;
            this.Q = 0;
            this.g1 = iDpToPx3;
            this.h1 = iDpToPx4;
            this.i1 = iDpToPx5;
            this.j1 = iDpToPx6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.L = null;
        }
        StringBuilder sb = new StringBuilder();
        this.m1 = sb;
        this.n1 = new Formatter(sb, Locale.getDefault());
        this.o1 = new Runnable() { // from class: lu3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        };
        Drawable drawable2 = this.L;
        if (drawable2 != null) {
            this.k1 = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.k1 = (Math.max(this.i1, Math.max(this.h1, this.j1)) + 1) / 2;
        }
        this.x1 = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.w1 = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mu3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.a.lambda$new$1(valueAnimator2);
            }
        });
        this.B1 = ij1.b;
        this.t1 = ij1.b;
        this.s1 = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public void hideScrubber(long j) {
        if (this.w1.isStarted()) {
            this.w1.cancel();
        }
        this.w1.setFloatValues(this.x1, 0.0f);
        this.w1.setDuration(j);
        this.w1.start();
    }

    public void showScrubber(long j) {
        if (this.w1.isStarted()) {
            this.w1.cancel();
        }
        this.y1 = false;
        this.w1.setFloatValues(this.x1, 1.0f);
        this.w1.setDuration(j);
        this.w1.start();
    }
}
