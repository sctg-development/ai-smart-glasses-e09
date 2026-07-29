package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.R;
import androidx.core.widget.NestedScrollView;
import defpackage.ld8;
import defpackage.li3;
import defpackage.xnb;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final String G = "TouchResponse";
    public static final boolean H = false;
    public static final int I = 1000;
    public static final float J = 1.0E-7f;
    public static final float[][] K = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    public static final float[][] L = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
    public static final int M = 0;
    public static final int N = 1;
    public static final int O = 2;
    public static final int P = 3;
    public static final int Q = 4;
    public static final int R = 5;
    public static final int S = 0;
    public static final int T = 1;
    public static final int U = 2;
    public static final int V = 3;
    public static final int W = 4;
    public static final int X = 5;
    public static final int Y = 6;
    public static final int Z = 1;
    public static final int a0 = 2;
    public static final int b0 = 4;
    public static final int c0 = 0;
    public static final int d0 = 1;
    public float A;
    public float B;
    public float C;
    public float D;
    public int E;
    public int F;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public float g;
    public float h;
    public float i;
    public float j;
    public int k;
    public boolean l;
    public float m;
    public float n;
    public boolean o;
    public float[] p;
    public int[] q;
    public float r;
    public float s;
    public final MotionLayout t;
    public float u;
    public float v;
    public boolean w;
    public float x;
    public int y;
    public float z;

    public class a implements View.OnTouchListener {
        public a(final c this$0) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    public class b implements NestedScrollView.d {
        public b(final c this$0) {
        }

        @Override // androidx.core.widget.NestedScrollView.d
        public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
        }
    }

    public c(Context context, MotionLayout layout, XmlPullParser parser) {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.g = 0.5f;
        this.h = 0.5f;
        this.i = 0.5f;
        this.j = 0.5f;
        this.k = -1;
        this.l = false;
        this.m = 0.0f;
        this.n = 1.0f;
        this.o = false;
        this.p = new float[2];
        this.q = new int[2];
        this.u = 4.0f;
        this.v = 1.2f;
        this.w = true;
        this.x = 1.0f;
        this.y = 0;
        this.z = 10.0f;
        this.A = 10.0f;
        this.B = 1.0f;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = 0;
        this.F = 0;
        this.t = layout;
        fillFromAttributeList(context, Xml.asAttributeSet(parser));
    }

    private void fill(TypedArray a2) {
        int indexCount = a2.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = a2.getIndex(i);
            if (index == R.styleable.OnSwipe_touchAnchorId) {
                this.d = a2.getResourceId(index, this.d);
            } else if (index == R.styleable.OnSwipe_touchAnchorSide) {
                int i2 = a2.getInt(index, this.a);
                this.a = i2;
                float[] fArr = K[i2];
                this.h = fArr[0];
                this.g = fArr[1];
            } else if (index == R.styleable.OnSwipe_dragDirection) {
                int i3 = a2.getInt(index, this.b);
                this.b = i3;
                float[][] fArr2 = L;
                if (i3 < fArr2.length) {
                    float[] fArr3 = fArr2[i3];
                    this.m = fArr3[0];
                    this.n = fArr3[1];
                } else {
                    this.n = Float.NaN;
                    this.m = Float.NaN;
                    this.l = true;
                }
            } else if (index == R.styleable.OnSwipe_maxVelocity) {
                this.u = a2.getFloat(index, this.u);
            } else if (index == R.styleable.OnSwipe_maxAcceleration) {
                this.v = a2.getFloat(index, this.v);
            } else if (index == R.styleable.OnSwipe_moveWhenScrollAtTop) {
                this.w = a2.getBoolean(index, this.w);
            } else if (index == R.styleable.OnSwipe_dragScale) {
                this.x = a2.getFloat(index, this.x);
            } else if (index == R.styleable.OnSwipe_dragThreshold) {
                this.z = a2.getFloat(index, this.z);
            } else if (index == R.styleable.OnSwipe_touchRegionId) {
                this.e = a2.getResourceId(index, this.e);
            } else if (index == R.styleable.OnSwipe_onTouchUp) {
                this.c = a2.getInt(index, this.c);
            } else if (index == R.styleable.OnSwipe_nestedScrollFlags) {
                this.y = a2.getInteger(index, 0);
            } else if (index == R.styleable.OnSwipe_limitBoundsTo) {
                this.f = a2.getResourceId(index, 0);
            } else if (index == R.styleable.OnSwipe_rotationCenterId) {
                this.k = a2.getResourceId(index, this.k);
            } else if (index == R.styleable.OnSwipe_springDamping) {
                this.A = a2.getFloat(index, this.A);
            } else if (index == R.styleable.OnSwipe_springMass) {
                this.B = a2.getFloat(index, this.B);
            } else if (index == R.styleable.OnSwipe_springStiffness) {
                this.C = a2.getFloat(index, this.C);
            } else if (index == R.styleable.OnSwipe_springStopThreshold) {
                this.D = a2.getFloat(index, this.D);
            } else if (index == R.styleable.OnSwipe_springBoundary) {
                this.E = a2.getInt(index, this.E);
            } else if (index == R.styleable.OnSwipe_autoCompleteMode) {
                this.F = a2.getInt(index, this.F);
            }
        }
    }

    private void fillFromAttributeList(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.OnSwipe);
        fill(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public float a(float dx, float dy) {
        return (dx * this.m) + (dy * this.n);
    }

    public RectF b(ViewGroup layout, RectF rect) {
        View viewFindViewById;
        int i = this.f;
        if (i == -1 || (viewFindViewById = layout.findViewById(i)) == null) {
            return null;
        }
        rect.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rect;
    }

    public int c() {
        return this.f;
    }

    public float d() {
        return this.v;
    }

    public boolean e() {
        return this.w;
    }

    public float f(float dx, float dy) {
        this.t.M(this.d, this.t.getProgress(), this.h, this.g, this.p);
        float f = this.m;
        if (f != 0.0f) {
            float[] fArr = this.p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (dx * f) / fArr[0];
        }
        float[] fArr2 = this.p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (dy * this.n) / fArr2[1];
    }

    public RectF g(ViewGroup layout, RectF rect) {
        View viewFindViewById;
        int i = this.e;
        if (i == -1 || (viewFindViewById = layout.findViewById(i)) == null) {
            return null;
        }
        rect.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rect;
    }

    public int getAnchorId() {
        return this.d;
    }

    public int getAutoCompleteMode() {
        return this.F;
    }

    public int getFlags() {
        return this.y;
    }

    public float getMaxVelocity() {
        return this.u;
    }

    public int getSpringBoundary() {
        return this.E;
    }

    public float getSpringDamping() {
        return this.A;
    }

    public float getSpringMass() {
        return this.B;
    }

    public float getSpringStiffness() {
        return this.C;
    }

    public float getSpringStopThreshold() {
        return this.D;
    }

    public int h() {
        return this.e;
    }

    public boolean i() {
        return this.o;
    }

    public void j(MotionEvent event, MotionLayout.i velocityTracker, int currentState, androidx.constraintlayout.motion.widget.b motionScene) {
        int i;
        if (this.l) {
            k(event, velocityTracker, currentState, motionScene);
            return;
        }
        velocityTracker.addMovement(event);
        int action = event.getAction();
        if (action == 0) {
            this.r = event.getRawX();
            this.s = event.getRawY();
            this.o = false;
            return;
        }
        if (action == 1) {
            this.o = false;
            velocityTracker.computeCurrentVelocity(1000);
            float xVelocity = velocityTracker.getXVelocity();
            float yVelocity = velocityTracker.getYVelocity();
            float progress = this.t.getProgress();
            int i2 = this.d;
            if (i2 != -1) {
                this.t.M(i2, progress, this.h, this.g, this.p);
            } else {
                float fMin = Math.min(this.t.getWidth(), this.t.getHeight());
                float[] fArr = this.p;
                fArr[1] = this.n * fMin;
                fArr[0] = fMin * this.m;
            }
            float f = this.m;
            float[] fArr2 = this.p;
            float fAbs = f != 0.0f ? xVelocity / fArr2[0] : yVelocity / fArr2[1];
            float f2 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f2 == 0.0f || f2 == 1.0f || (i = this.c) == 3) {
                if (0.0f >= f2 || 1.0f <= f2) {
                    this.t.setState(MotionLayout.m.FINISHED);
                    return;
                }
                return;
            }
            float f3 = ((double) f2) < 0.5d ? 0.0f : 1.0f;
            if (i == 6) {
                if (progress + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f3 = 1.0f;
            }
            if (this.c == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f3 = 0.0f;
            }
            this.t.touchAnimateTo(this.c, f3, fAbs);
            if (0.0f >= progress || 1.0f <= progress) {
                this.t.setState(MotionLayout.m.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = event.getRawY() - this.s;
        float rawX = event.getRawX() - this.r;
        if (Math.abs((this.m * rawX) + (this.n * rawY)) > this.z || this.o) {
            float progress2 = this.t.getProgress();
            if (!this.o) {
                this.o = true;
                this.t.setProgress(progress2);
            }
            int i3 = this.d;
            if (i3 != -1) {
                this.t.M(i3, progress2, this.h, this.g, this.p);
            } else {
                float fMin2 = Math.min(this.t.getWidth(), this.t.getHeight());
                float[] fArr3 = this.p;
                fArr3[1] = this.n * fMin2;
                fArr3[0] = fMin2 * this.m;
            }
            float f4 = this.m;
            float[] fArr4 = this.p;
            if (Math.abs(((f4 * fArr4[0]) + (this.n * fArr4[1])) * this.x) < 0.01d) {
                float[] fArr5 = this.p;
                fArr5[0] = 0.01f;
                fArr5[1] = 0.01f;
            }
            float fMax = Math.max(Math.min(progress2 + (this.m != 0.0f ? rawX / this.p[0] : rawY / this.p[1]), 1.0f), 0.0f);
            if (this.c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.t.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.t.J(progress3 == 0.0f);
                }
                this.t.setProgress(fMax);
                velocityTracker.computeCurrentVelocity(1000);
                this.t.D1 = this.m != 0.0f ? velocityTracker.getXVelocity() / this.p[0] : velocityTracker.getYVelocity() / this.p[1];
            } else {
                this.t.D1 = 0.0f;
            }
            this.r = event.getRawX();
            this.s = event.getRawY();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0270  */
    /* JADX WARN: Code duplicated, block: B:58:0x0294  */
    /* JADX WARN: Code duplicated, block: B:61:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x02be  */
    public void k(MotionEvent event, MotionLayout.i velocityTracker, int currentState, androidx.constraintlayout.motion.widget.b motionScene) {
        float left;
        float f;
        int top;
        int bottom;
        int i;
        float degrees;
        float f2;
        int i2;
        velocityTracker.addMovement(event);
        int action = event.getAction();
        if (action == 0) {
            this.r = event.getRawX();
            this.s = event.getRawY();
            this.o = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            event.getRawY();
            event.getRawX();
            float width = this.t.getWidth() / 2.0f;
            float height = this.t.getHeight() / 2.0f;
            int i3 = this.k;
            if (i3 != -1) {
                View viewFindViewById = this.t.findViewById(i3);
                this.t.getLocationOnScreen(this.q);
                float left2 = this.q[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
                height = ((viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f) + this.q[1];
                width = left2;
            } else {
                int i4 = this.d;
                if (i4 != -1) {
                    View viewFindViewById2 = this.t.findViewById(this.t.O(i4).getAnimateRelativeTo());
                    if (viewFindViewById2 == null) {
                        Log.e(G, "could not find view to animate to");
                    } else {
                        this.t.getLocationOnScreen(this.q);
                        width = this.q[0] + ((viewFindViewById2.getLeft() + viewFindViewById2.getRight()) / 2.0f);
                        height = this.q[1] + ((viewFindViewById2.getTop() + viewFindViewById2.getBottom()) / 2.0f);
                    }
                }
            }
            float rawX = event.getRawX() - width;
            float rawY = event.getRawY() - height;
            double dAtan2 = Math.atan2(event.getRawY() - height, event.getRawX() - width);
            float fAtan2 = (float) (((dAtan2 - Math.atan2(this.s - height, this.r - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.o) {
                float progress = this.t.getProgress();
                if (!this.o) {
                    this.o = true;
                    this.t.setProgress(progress);
                }
                int i5 = this.d;
                if (i5 != -1) {
                    this.t.M(i5, progress, this.h, this.g, this.p);
                    float[] fArr = this.p;
                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                } else {
                    this.p[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(progress + ((fAtan2 * this.x) / this.p[1]), 1.0f), 0.0f);
                float progress2 = this.t.getProgress();
                if (fMax != progress2) {
                    if (progress2 == 0.0f || progress2 == 1.0f) {
                        this.t.J(progress2 == 0.0f);
                    }
                    this.t.setProgress(fMax);
                    velocityTracker.computeCurrentVelocity(1000);
                    float xVelocity = velocityTracker.getXVelocity();
                    double yVelocity = velocityTracker.getYVelocity();
                    double d = xVelocity;
                    this.t.D1 = (float) Math.toDegrees((float) ((Math.hypot(yVelocity, d) * Math.sin(Math.atan2(yVelocity, d) - dAtan2)) / Math.hypot(rawX, rawY)));
                } else {
                    this.t.D1 = 0.0f;
                }
                this.r = event.getRawX();
                this.s = event.getRawY();
                return;
            }
            return;
        }
        this.o = false;
        velocityTracker.computeCurrentVelocity(16);
        float xVelocity2 = velocityTracker.getXVelocity();
        float yVelocity2 = velocityTracker.getYVelocity();
        float progress3 = this.t.getProgress();
        float width2 = this.t.getWidth() / 2.0f;
        float height2 = this.t.getHeight() / 2.0f;
        int i6 = this.k;
        if (i6 == -1) {
            int i7 = this.d;
            if (i7 != -1) {
                View viewFindViewById3 = this.t.findViewById(this.t.O(i7).getAnimateRelativeTo());
                this.t.getLocationOnScreen(this.q);
                left = this.q[0] + ((viewFindViewById3.getLeft() + viewFindViewById3.getRight()) / 2.0f);
                f = this.q[1];
                top = viewFindViewById3.getTop();
                bottom = viewFindViewById3.getBottom();
            }
            float rawX2 = event.getRawX() - width2;
            float rawY2 = event.getRawY() - height2;
            double degrees2 = Math.toDegrees(Math.atan2(rawY2, rawX2));
            i = this.d;
            if (i != -1) {
                this.t.M(i, progress3, this.h, this.g, this.p);
                float[] fArr2 = this.p;
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
            } else {
                this.p[1] = 360.0f;
            }
            degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity2 + rawY2, xVelocity2 + rawX2)) - degrees2)) * 62.5f;
            if (Float.isNaN(degrees)) {
                f2 = progress3;
            } else {
                f2 = (((degrees * 3.0f) * this.x) / this.p[1]) + progress3;
            }
            if (f2 != 0.0f || f2 == 1.0f || (i2 = this.c) == 3) {
                if (0.0f < f2 || 1.0f <= f2) {
                    this.t.setState(MotionLayout.m.FINISHED);
                }
                return;
            }
            float fAbs = (degrees * this.x) / this.p[1];
            float f3 = ((double) f2) < 0.5d ? 0.0f : 1.0f;
            if (i2 == 6) {
                if (progress3 + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f3 = 1.0f;
            }
            if (this.c == 7) {
                if (progress3 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f3 = 0.0f;
            }
            this.t.touchAnimateTo(this.c, f3, fAbs * 3.0f);
            if (0.0f >= progress3 || 1.0f <= progress3) {
                this.t.setState(MotionLayout.m.FINISHED);
                return;
            }
            return;
        }
        View viewFindViewById4 = this.t.findViewById(i6);
        this.t.getLocationOnScreen(this.q);
        left = this.q[0] + ((viewFindViewById4.getLeft() + viewFindViewById4.getRight()) / 2.0f);
        f = this.q[1];
        top = viewFindViewById4.getTop();
        bottom = viewFindViewById4.getBottom();
        height2 = f + ((top + bottom) / 2.0f);
        width2 = left;
        float rawX3 = event.getRawX() - width2;
        float rawY3 = event.getRawY() - height2;
        double degrees3 = Math.toDegrees(Math.atan2(rawY3, rawX3));
        i = this.d;
        if (i != -1) {
            this.t.M(i, progress3, this.h, this.g, this.p);
            float[] fArr3 = this.p;
            fArr3[1] = (float) Math.toDegrees(fArr3[1]);
        } else {
            this.p[1] = 360.0f;
        }
        degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity2 + rawY3, xVelocity2 + rawX3)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees)) {
            f2 = (((degrees * 3.0f) * this.x) / this.p[1]) + progress3;
        } else {
            f2 = progress3;
        }
        if (f2 != 0.0f) {
        }
        if (0.0f < f2) {
        }
        this.t.setState(MotionLayout.m.FINISHED);
    }

    public void l(float dx, float dy) {
        float progress = this.t.getProgress();
        if (!this.o) {
            this.o = true;
            this.t.setProgress(progress);
        }
        this.t.M(this.d, progress, this.h, this.g, this.p);
        float f = this.m;
        float[] fArr = this.p;
        if (Math.abs((f * fArr[0]) + (this.n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f2 = this.m;
        float fMax = Math.max(Math.min(progress + (f2 != 0.0f ? (dx * f2) / this.p[0] : (dy * this.n) / this.p[1]), 1.0f), 0.0f);
        if (fMax != this.t.getProgress()) {
            this.t.setProgress(fMax);
        }
    }

    public void m(float dx, float dy) {
        this.o = false;
        float progress = this.t.getProgress();
        this.t.M(this.d, progress, this.h, this.g, this.p);
        float f = this.m;
        float[] fArr = this.p;
        float f2 = f != 0.0f ? (dx * f) / fArr[0] : (dy * this.n) / fArr[1];
        if (!Float.isNaN(f2)) {
            progress += f2 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z = progress != 1.0f;
            int i = this.c;
            if ((i != 3) && z) {
                this.t.touchAnimateTo(i, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f2);
            }
        }
    }

    public void n(int autoCompleteMode) {
        this.F = autoCompleteMode;
    }

    public void o(float lastTouchX, float lastTouchY) {
        this.r = lastTouchX;
        this.s = lastTouchY;
    }

    public void p(float lastTouchX, float lastTouchY) {
        this.r = lastTouchX;
        this.s = lastTouchY;
        this.o = false;
    }

    public void q() {
        View viewFindViewById;
        int i = this.d;
        if (i != -1) {
            viewFindViewById = this.t.findViewById(i);
            if (viewFindViewById == null) {
                Log.e(G, "cannot find TouchAnchorId @id/" + li3.getName(this.t.getContext(), this.d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new a(this));
            nestedScrollView.setOnScrollChangeListener(new b(this));
        }
    }

    public void setAnchorId(int id) {
        this.d = id;
    }

    public void setMaxAcceleration(float acceleration) {
        this.v = acceleration;
    }

    public void setMaxVelocity(float velocity) {
        this.u = velocity;
    }

    public void setRTL(boolean rtl) {
        if (rtl) {
            float[][] fArr = L;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = K;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = L;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = K;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = K[this.a];
        this.h = fArr5[0];
        this.g = fArr5[1];
        int i = this.b;
        float[][] fArr6 = L;
        if (i >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i];
        this.m = fArr7[0];
        this.n = fArr7[1];
    }

    public void setTouchAnchorLocation(float x, float y) {
        this.h = x;
        this.g = y;
    }

    public void setTouchUpMode(int touchUpMode) {
        this.c = touchUpMode;
    }

    public String toString() {
        if (Float.isNaN(this.m)) {
            return ld8.i;
        }
        return this.m + " , " + this.n;
    }

    public c(MotionLayout layout, xnb onSwipe) {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.g = 0.5f;
        this.h = 0.5f;
        this.i = 0.5f;
        this.j = 0.5f;
        this.k = -1;
        this.l = false;
        this.m = 0.0f;
        this.n = 1.0f;
        this.o = false;
        this.p = new float[2];
        this.q = new int[2];
        this.u = 4.0f;
        this.v = 1.2f;
        this.w = true;
        this.x = 1.0f;
        this.y = 0;
        this.z = 10.0f;
        this.A = 10.0f;
        this.B = 1.0f;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = 0;
        this.F = 0;
        this.t = layout;
        this.d = onSwipe.getTouchAnchorId();
        int touchAnchorSide = onSwipe.getTouchAnchorSide();
        this.a = touchAnchorSide;
        if (touchAnchorSide != -1) {
            float[] fArr = K[touchAnchorSide];
            this.h = fArr[0];
            this.g = fArr[1];
        }
        int dragDirection = onSwipe.getDragDirection();
        this.b = dragDirection;
        float[][] fArr2 = L;
        if (dragDirection < fArr2.length) {
            float[] fArr3 = fArr2[dragDirection];
            this.m = fArr3[0];
            this.n = fArr3[1];
        } else {
            this.n = Float.NaN;
            this.m = Float.NaN;
            this.l = true;
        }
        this.u = onSwipe.getMaxVelocity();
        this.v = onSwipe.getMaxAcceleration();
        this.w = onSwipe.getMoveWhenScrollAtTop();
        this.x = onSwipe.getDragScale();
        this.z = onSwipe.getDragThreshold();
        this.e = onSwipe.getTouchRegionId();
        this.c = onSwipe.getOnTouchUp();
        this.y = onSwipe.getNestedScrollFlags();
        this.f = onSwipe.getLimitBoundsTo();
        this.k = onSwipe.getRotationCenterId();
        this.E = onSwipe.getSpringBoundary();
        this.A = onSwipe.getSpringDamping();
        this.B = onSwipe.getSpringMass();
        this.C = onSwipe.getSpringStiffness();
        this.D = onSwipe.getSpringStopThreshold();
        this.F = onSwipe.getAutoCompleteMode();
    }
}
