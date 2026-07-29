package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R;
import defpackage.a17;
import defpackage.ao0;
import defpackage.bua;
import defpackage.cu2;
import defpackage.d77;
import defpackage.dfc;
import defpackage.e7h;
import defpackage.g77;
import defpackage.hkh;
import defpackage.hu5;
import defpackage.ija;
import defpackage.iu2;
import defpackage.j43;
import defpackage.j9h;
import defpackage.jpe;
import defpackage.ju2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.li3;
import defpackage.nrf;
import defpackage.od8;
import defpackage.ou6;
import defpackage.rhf;
import defpackage.smd;
import defpackage.u04;
import defpackage.uih;
import defpackage.wja;
import defpackage.zia;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements bua {
    public static final int b3 = 0;
    public static final int c3 = 1;
    public static final int d3 = 2;
    public static final int e3 = 3;
    public static final int f3 = 4;
    public static final int g3 = 5;
    public static final int h3 = 6;
    public static final int i3 = 7;
    public static final String j3 = "MotionLayout";
    public static final boolean k3 = false;
    public static boolean l3 = false;
    public static final int m3 = 0;
    public static final int n3 = 1;
    public static final int o3 = 2;
    public static final int p3 = 50;
    public static final int q3 = 0;
    public static final int r3 = 1;
    public static final int s3 = 2;
    public static final int t3 = 3;
    public static final float u3 = 1.0E-5f;
    public androidx.constraintlayout.motion.widget.b A1;
    public int A2;
    public Interpolator B1;
    public int B2;
    public Interpolator C1;
    public int C2;
    public float D1;
    public int D2;
    public int E1;
    public int E2;
    public int F1;
    public float F2;
    public int G1;
    public od8 G2;
    public int H1;
    public boolean H2;
    public int I1;
    public k I2;
    public boolean J1;
    public Runnable J2;
    public HashMap<View, zia> K1;
    public int[] K2;
    public long L1;
    public int L2;
    public float M1;
    public boolean M2;
    public float N1;
    public int N2;
    public float O1;
    public HashMap<View, uih> O2;
    public long P1;
    public int P2;
    public float Q1;
    public int Q2;
    public boolean R1;
    public int R2;
    public boolean S1;
    public Rect S2;
    public boolean T1;
    public boolean T2;
    public l U1;
    public m U2;
    public float V1;
    public h V2;
    public float W1;
    public boolean W2;
    public int X1;
    public RectF X2;
    public g Y1;
    public View Y2;
    public boolean Z1;
    public Matrix Z2;
    public rhf a2;
    public ArrayList<Integer> a3;
    public f b2;
    public u04 c2;
    public boolean d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public float j2;
    public float k2;
    public long l2;
    public float m2;
    public boolean n2;
    public ArrayList<MotionHelper> o2;
    public ArrayList<MotionHelper> p2;
    public ArrayList<MotionHelper> q2;
    public CopyOnWriteArrayList<l> r2;
    public int s2;
    public long t2;
    public float u2;
    public int v2;
    public float w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.I2.a();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.M2 = false;
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ View a;

        public c(final MotionLayout this$0, final View val$target) {
            this.a = val$target;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setNestedScrollingEnabled(true);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.I2.a();
        }
    }

    public static /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m.values().length];
            a = iArr;
            try {
                iArr[m.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[m.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[m.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[m.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class f extends ija {
        public float a = 0.0f;
        public float b = 0.0f;
        public float c;

        public f() {
        }

        public void config(float velocity, float position, float maxAcceleration) {
            this.a = velocity;
            this.b = position;
            this.c = maxAcceleration;
        }

        @Override // defpackage.ija, android.animation.TimeInterpolator
        public float getInterpolation(float time) {
            float f;
            float f2;
            float f3 = this.a;
            if (f3 > 0.0f) {
                float f4 = this.c;
                if (f3 / f4 < time) {
                    time = f3 / f4;
                }
                MotionLayout.this.D1 = f3 - (f4 * time);
                f = (f3 * time) - (((f4 * time) * time) / 2.0f);
                f2 = this.b;
            } else {
                float f5 = this.c;
                if ((-f3) / f5 < time) {
                    time = (-f3) / f5;
                }
                MotionLayout.this.D1 = (f5 * time) + f3;
                f = (f3 * time) + (((f5 * time) * time) / 2.0f);
                f2 = this.b;
            }
            return f + f2;
        }

        @Override // defpackage.ija
        public float getVelocity() {
            return MotionLayout.this.D1;
        }
    }

    public class g {
        public static final int v = 16;
        public float[] a;
        public int[] b;
        public float[] c;
        public Path d;
        public Paint e;
        public Paint f;
        public Paint g;
        public Paint h;
        public Paint i;
        public float[] j;
        public DashPathEffect p;
        public int q;
        public int t;
        public final int k = -21965;
        public final int l = -2067046;
        public final int m = -13391360;
        public final int n = 1996488704;
        public final int o = 10;
        public Rect r = new Rect();
        public boolean s = false;

        public g() {
            this.t = 1;
            Paint paint = new Paint();
            this.e = paint;
            paint.setAntiAlias(true);
            this.e.setColor(-21965);
            this.e.setStrokeWidth(2.0f);
            Paint paint2 = this.e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f = paint3;
            paint3.setAntiAlias(true);
            this.f.setColor(-2067046);
            this.f.setStrokeWidth(2.0f);
            this.f.setStyle(style);
            Paint paint4 = new Paint();
            this.g = paint4;
            paint4.setAntiAlias(true);
            this.g.setColor(-13391360);
            this.g.setStrokeWidth(2.0f);
            this.g.setStyle(style);
            Paint paint5 = new Paint();
            this.h = paint5;
            paint5.setAntiAlias(true);
            this.h.setColor(-13391360);
            this.h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.j = new float[8];
            Paint paint6 = new Paint();
            this.i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.p = dashPathEffect;
            this.g.setPathEffect(dashPathEffect);
            this.c = new float[100];
            this.b = new int[50];
            if (this.s) {
                this.e.setStrokeWidth(8.0f);
                this.i.setStrokeWidth(8.0f);
                this.f.setStrokeWidth(8.0f);
                this.t = 4;
            }
        }

        private void drawBasicPath(Canvas canvas) {
            canvas.drawLines(this.a, this.e);
        }

        private void drawPathAsConfigured(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.q; i++) {
                int i2 = this.b[i];
                if (i2 == 1) {
                    z = true;
                }
                if (i2 == 0) {
                    z2 = true;
                }
            }
            if (z) {
                drawPathRelative(canvas);
            }
            if (z2) {
                drawPathCartesian(canvas);
            }
        }

        private void drawPathCartesian(Canvas canvas) {
            float[] fArr = this.a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.g);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.g);
        }

        private void drawPathCartesianTicks(Canvas canvas, float x, float y) {
            float[] fArr = this.a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            float fMin = Math.min(f, f3);
            float fMax = Math.max(f2, f4);
            float fMin2 = x - Math.min(f, f3);
            float fMax2 = Math.max(f2, f4) - y;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f3 - f))) + 0.5d)) / 100.0f);
            a(str, this.h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.r.width() / 2)) + fMin, y - 20.0f, this.h);
            canvas.drawLine(x, y, Math.min(f, f3), y, this.g);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f4 - f2))) + 0.5d)) / 100.0f);
            a(str2, this.h);
            canvas.drawText(str2, x + 5.0f, fMax - ((fMax2 / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(x, y, x, Math.max(f2, f4), this.g);
        }

        private void drawPathRelative(Canvas canvas) {
            float[] fArr = this.a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.g);
        }

        private void drawPathRelativeTicks(Canvas canvas, float x, float y) {
            float[] fArr = this.a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f - f3, f2 - f4);
            float f5 = f3 - f;
            float f6 = f4 - f2;
            float f7 = (((x - f) * f5) + ((y - f2) * f6)) / (fHypot * fHypot);
            float f8 = f + (f5 * f7);
            float f9 = f2 + (f7 * f6);
            Path path = new Path();
            path.moveTo(x, y);
            path.lineTo(f8, f9);
            float fHypot2 = (float) Math.hypot(f8 - x, f9 - y);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            a(str, this.h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.r.width() / 2), -20.0f, this.h);
            canvas.drawLine(x, y, f8, f9, this.g);
        }

        private void drawPathScreenTicks(Canvas canvas, float x, float y, int viewWidth, int viewHeight) {
            String str = "" + (((int) (((double) (((x - (viewWidth / 2)) * 100.0f) / (MotionLayout.this.getWidth() - viewWidth))) + 0.5d)) / 100.0f);
            a(str, this.h);
            canvas.drawText(str, ((x / 2.0f) - (this.r.width() / 2)) + 0.0f, y - 20.0f, this.h);
            canvas.drawLine(x, y, Math.min(0.0f, 1.0f), y, this.g);
            String str2 = "" + (((int) (((double) (((y - (viewHeight / 2)) * 100.0f) / (MotionLayout.this.getHeight() - viewHeight))) + 0.5d)) / 100.0f);
            a(str2, this.h);
            canvas.drawText(str2, x + 5.0f, 0.0f - ((y / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(x, y, x, Math.max(0.0f, 1.0f), this.g);
        }

        private void drawRectangle(Canvas canvas, zia motionController) {
            this.d.reset();
            for (int i = 0; i <= 50; i++) {
                motionController.f(i / 50, this.j, 0);
                Path path = this.d;
                float[] fArr = this.j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.d;
                float[] fArr2 = this.j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.d;
                float[] fArr3 = this.j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.d;
                float[] fArr4 = this.j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.d.close();
            }
            this.e.setColor(jpe.a.i);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.d, this.e);
            canvas.translate(-2.0f, -2.0f);
            this.e.setColor(-65536);
            canvas.drawPath(this.d, this.e);
        }

        private void drawTicks(Canvas canvas, int mode, int keyFrames, zia motionController) {
            int width;
            int height;
            View view = motionController.b;
            if (view != null) {
                width = view.getWidth();
                height = motionController.b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i = 1; i < keyFrames - 1; i++) {
                if (mode != 4 || this.b[i - 1] != 0) {
                    float[] fArr = this.c;
                    int i2 = i * 2;
                    float f = fArr[i2];
                    float f2 = fArr[i2 + 1];
                    this.d.reset();
                    this.d.moveTo(f, f2 + 10.0f);
                    this.d.lineTo(f + 10.0f, f2);
                    this.d.lineTo(f, f2 - 10.0f);
                    this.d.lineTo(f - 10.0f, f2);
                    this.d.close();
                    int i3 = i - 1;
                    motionController.k(i3);
                    if (mode == 4) {
                        int i4 = this.b[i3];
                        if (i4 == 1) {
                            drawPathRelativeTicks(canvas, f - 0.0f, f2 - 0.0f);
                        } else if (i4 == 0) {
                            drawPathCartesianTicks(canvas, f - 0.0f, f2 - 0.0f);
                        } else {
                            if (i4 == 2) {
                                drawPathScreenTicks(canvas, f - 0.0f, f2 - 0.0f, width, height);
                            }
                            canvas.drawPath(this.d, this.i);
                        }
                        canvas.drawPath(this.d, this.i);
                    } else {
                        f2 = f2;
                        f = f;
                    }
                    if (mode == 2) {
                        drawPathRelativeTicks(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (mode == 3) {
                        drawPathCartesianTicks(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (mode == 6) {
                        drawPathScreenTicks(canvas, f - 0.0f, f2 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.d, this.i);
                }
            }
            float[] fArr2 = this.a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f);
                float[] fArr3 = this.a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f);
            }
        }

        private void drawTranslation(Canvas canvas, float x1, float y1, float x2, float y2) {
            canvas.drawRect(x1, y1, x2, y2, this.g);
            canvas.drawLine(x1, y1, x2, y2, this.g);
        }

        public void a(String text, Paint paint) {
            paint.getTextBounds(text, 0, text.length(), this.r);
        }

        public void draw(Canvas canvas, HashMap<View, zia> frameArrayList, int duration, int debugPath) {
            if (frameArrayList == null || frameArrayList.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (debugPath & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.G1) + j9h.c + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.e);
            }
            for (zia ziaVar : frameArrayList.values()) {
                int drawPath = ziaVar.getDrawPath();
                if (debugPath > 0 && drawPath == 0) {
                    drawPath = 1;
                }
                if (drawPath != 0) {
                    this.q = ziaVar.d(this.c, this.b);
                    if (drawPath >= 1) {
                        int i = duration / 16;
                        float[] fArr = this.a;
                        if (fArr == null || fArr.length != i * 2) {
                            this.a = new float[i * 2];
                            this.d = new Path();
                        }
                        int i2 = this.t;
                        canvas.translate(i2, i2);
                        this.e.setColor(1996488704);
                        this.i.setColor(1996488704);
                        this.f.setColor(1996488704);
                        this.g.setColor(1996488704);
                        ziaVar.e(this.a, i);
                        drawAll(canvas, drawPath, this.q, ziaVar);
                        this.e.setColor(-21965);
                        this.f.setColor(-2067046);
                        this.i.setColor(-2067046);
                        this.g.setColor(-13391360);
                        int i3 = this.t;
                        canvas.translate(-i3, -i3);
                        drawAll(canvas, drawPath, this.q, ziaVar);
                        if (drawPath == 5) {
                            drawRectangle(canvas, ziaVar);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void drawAll(Canvas canvas, int mode, int keyFrames, zia motionController) {
            if (mode == 4) {
                drawPathAsConfigured(canvas);
            }
            if (mode == 2) {
                drawPathRelative(canvas);
            }
            if (mode == 3) {
                drawPathCartesian(canvas);
            }
            drawBasicPath(canvas);
            drawTicks(canvas, mode, keyFrames, motionController);
        }
    }

    public class h {
        public ju2 a = new ju2();
        public ju2 b = new ju2();
        public androidx.constraintlayout.widget.d c = null;
        public androidx.constraintlayout.widget.d d = null;
        public int e;
        public int f;

        public h() {
        }

        private void computeStartEndSize(int widthMeasureSpec, int heightMeasureSpec) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.F1 == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                ju2 ju2Var = this.b;
                androidx.constraintlayout.widget.d dVar = this.d;
                motionLayout2.h(ju2Var, optimizationLevel, (dVar == null || dVar.d == 0) ? widthMeasureSpec : heightMeasureSpec, (dVar == null || dVar.d == 0) ? heightMeasureSpec : widthMeasureSpec);
                androidx.constraintlayout.widget.d dVar2 = this.c;
                if (dVar2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    ju2 ju2Var2 = this.a;
                    int i = dVar2.d;
                    int i2 = i == 0 ? widthMeasureSpec : heightMeasureSpec;
                    if (i == 0) {
                        widthMeasureSpec = heightMeasureSpec;
                    }
                    motionLayout3.h(ju2Var2, optimizationLevel, i2, widthMeasureSpec);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.d dVar3 = this.c;
            if (dVar3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                ju2 ju2Var3 = this.a;
                int i3 = dVar3.d;
                motionLayout4.h(ju2Var3, optimizationLevel, i3 == 0 ? widthMeasureSpec : heightMeasureSpec, i3 == 0 ? heightMeasureSpec : widthMeasureSpec);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            ju2 ju2Var4 = this.b;
            androidx.constraintlayout.widget.d dVar4 = this.d;
            int i4 = (dVar4 == null || dVar4.d == 0) ? widthMeasureSpec : heightMeasureSpec;
            if (dVar4 == null || dVar4.d == 0) {
                widthMeasureSpec = heightMeasureSpec;
            }
            motionLayout5.h(ju2Var4, optimizationLevel, i4, widthMeasureSpec);
        }

        @nrf({"LogConditional"})
        private void debugLayout(String title, ju2 c) {
            String str = title + com.blankj.utilcode.util.f.z + li3.getName((View) c.getCompanionWidget());
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ========= ");
            sb.append(c);
            int size = c.getChildren().size();
            for (int i = 0; i < size; i++) {
                String str2 = str + "[" + i + "] ";
                iu2 iu2Var = c.getChildren().get(i);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                cu2 cu2Var = iu2Var.R.f;
                String str3 = j43.m;
                sb2.append(cu2Var != null ? "T" : j43.m);
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string);
                sb3.append(iu2Var.T.f != null ? "B" : j43.m);
                String string2 = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(string2);
                sb4.append(iu2Var.Q.f != null ? "L" : j43.m);
                String string3 = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string3);
                if (iu2Var.S.f != null) {
                    str3 = "R";
                }
                sb5.append(str3);
                String string4 = sb5.toString();
                View view = (View) iu2Var.getCompanionWidget();
                String name = li3.getName(view);
                if (view instanceof TextView) {
                    name = name + wja.c + ((Object) ((TextView) view).getText()) + wja.d;
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str2);
                sb6.append(ou6.a.d);
                sb6.append(name);
                sb6.append(com.blankj.utilcode.util.f.z);
                sb6.append(iu2Var);
                sb6.append(com.blankj.utilcode.util.f.z);
                sb6.append(string4);
            }
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            sb7.append(" done. ");
        }

        @nrf({"LogConditional"})
        private void debugLayoutParam(String str, ConstraintLayout.b params) {
            StringBuilder sb = new StringBuilder();
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append(params.t != -1 ? "SS" : e7h.c.d);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(params.s != -1 ? "|SE" : "|__");
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string2);
            sb3.append(params.u != -1 ? "|ES" : "|__");
            String string3 = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string3);
            sb4.append(params.v != -1 ? "|EE" : "|__");
            String string4 = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string4);
            sb5.append(params.e != -1 ? "|LL" : "|__");
            String string5 = sb5.toString();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string5);
            sb6.append(params.f != -1 ? "|LR" : "|__");
            String string6 = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string6);
            sb7.append(params.g != -1 ? "|RL" : "|__");
            String string7 = sb7.toString();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(string7);
            sb8.append(params.h != -1 ? "|RR" : "|__");
            String string8 = sb8.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(string8);
            sb9.append(params.i != -1 ? "|TT" : "|__");
            String string9 = sb9.toString();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(string9);
            sb10.append(params.j != -1 ? "|TB" : "|__");
            String string10 = sb10.toString();
            StringBuilder sb11 = new StringBuilder();
            sb11.append(string10);
            sb11.append(params.k != -1 ? "|BT" : "|__");
            String string11 = sb11.toString();
            StringBuilder sb12 = new StringBuilder();
            sb12.append(string11);
            sb12.append(params.l != -1 ? "|BB" : "|__");
            String string12 = sb12.toString();
            StringBuilder sb13 = new StringBuilder();
            sb13.append(str);
            sb13.append(string12);
        }

        @nrf({"LogConditional"})
        private void debugWidget(String str, iu2 child) {
            String string;
            String string2;
            String string3;
            StringBuilder sb = new StringBuilder();
            sb.append(com.blankj.utilcode.util.f.z);
            cu2 cu2Var = child.R.f;
            String string4 = e7h.c.d;
            if (cu2Var != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("T");
                sb2.append(child.R.f.e == cu2.b.TOP ? "T" : "B");
                string = sb2.toString();
            } else {
                string = e7h.c.d;
            }
            sb.append(string);
            String string5 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string5);
            if (child.T.f != null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("B");
                sb4.append(child.T.f.e == cu2.b.TOP ? "T" : "B");
                string2 = sb4.toString();
            } else {
                string2 = e7h.c.d;
            }
            sb3.append(string2);
            String string6 = sb3.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string6);
            if (child.Q.f != null) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append("L");
                sb6.append(child.Q.f.e == cu2.b.LEFT ? "L" : "R");
                string3 = sb6.toString();
            } else {
                string3 = e7h.c.d;
            }
            sb5.append(string3);
            String string7 = sb5.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string7);
            if (child.S.f != null) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append("R");
                sb8.append(child.S.f.e == cu2.b.LEFT ? "L" : "R");
                string4 = sb8.toString();
            }
            sb7.append(string4);
            String string8 = sb7.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(str);
            sb9.append(string8);
            sb9.append(" ---  ");
            sb9.append(child);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void setupConstraintWidget(ju2 base, androidx.constraintlayout.widget.d cSet) {
            SparseArray<iu2> sparseArray = new SparseArray<>();
            Constraints.a aVar = new Constraints.a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, base);
            sparseArray.put(MotionLayout.this.getId(), base);
            if (cSet != null && cSet.d != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.h(this.b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            for (iu2 iu2Var : base.getChildren()) {
                iu2Var.setAnimated(true);
                sparseArray.put(((View) iu2Var.getCompanionWidget()).getId(), iu2Var);
            }
            for (iu2 iu2Var2 : base.getChildren()) {
                View view = (View) iu2Var2.getCompanionWidget();
                cSet.applyToLayoutParams(view.getId(), aVar);
                iu2Var2.setWidth(cSet.getWidth(view.getId()));
                iu2Var2.setHeight(cSet.getHeight(view.getId()));
                if (view instanceof ConstraintHelper) {
                    cSet.applyToHelper((ConstraintHelper) view, iu2Var2, aVar, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).validateParams();
                    }
                }
                aVar.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.c(false, view, iu2Var2, aVar, sparseArray);
                if (cSet.getVisibilityMode(view.getId()) == 1) {
                    iu2Var2.setVisibility(view.getVisibility());
                } else {
                    iu2Var2.setVisibility(cSet.getVisibility(view.getId()));
                }
            }
            for (iu2 iu2Var3 : base.getChildren()) {
                if (iu2Var3 instanceof hkh) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) iu2Var3.getCompanionWidget();
                    d77 d77Var = (d77) iu2Var3;
                    constraintHelper.updatePreLayout(base, d77Var, sparseArray);
                    ((hkh) d77Var).captureWidgets();
                }
            }
        }

        public void a(ju2 src, ju2 dest) {
            iu2 g77Var;
            ArrayList<iu2> children = src.getChildren();
            HashMap<iu2, iu2> map = new HashMap<>();
            map.put(src, dest);
            dest.getChildren().clear();
            dest.copy(src, map);
            for (iu2 iu2Var : children) {
                if (iu2Var instanceof ao0) {
                    g77Var = new ao0();
                } else if (iu2Var instanceof a17) {
                    g77Var = new a17();
                } else if (iu2Var instanceof hu5) {
                    g77Var = new hu5();
                } else if (iu2Var instanceof dfc) {
                    g77Var = new dfc();
                } else {
                    g77Var = iu2Var instanceof d77 ? new g77() : new iu2();
                }
                dest.add(g77Var);
                map.put(iu2Var, g77Var);
            }
            for (iu2 iu2Var2 : children) {
                map.get(iu2Var2).copy(iu2Var2, map);
            }
        }

        public iu2 b(ju2 container, View view) {
            if (container.getCompanionWidget() == view) {
                return container;
            }
            ArrayList<iu2> children = container.getChildren();
            int size = children.size();
            for (int i = 0; i < size; i++) {
                iu2 iu2Var = children.get(i);
                if (iu2Var.getCompanionWidget() == view) {
                    return iu2Var;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:26:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:27:0x0108  */
        /* JADX WARN: Code duplicated, block: B:29:0x010e  */
        /* JADX WARN: Code duplicated, block: B:42:0x013c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x013c A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:29:0x010e, please report this as an issue */
        public void build() {
            iu2 iu2VarB;
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.K1.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr = new int[childCount];
            for (int i = 0; i < childCount; i++) {
                View childAt = MotionLayout.this.getChildAt(i);
                zia ziaVar = new zia(childAt);
                int id = childAt.getId();
                iArr[i] = id;
                sparseArray.put(id, ziaVar);
                MotionLayout.this.K1.put(childAt, ziaVar);
            }
            int i2 = 0;
            while (i2 < childCount) {
                View childAt2 = MotionLayout.this.getChildAt(i2);
                zia ziaVar2 = MotionLayout.this.K1.get(childAt2);
                if (ziaVar2 == null) {
                    sparseArray = sparseArray;
                } else {
                    if (this.c != null) {
                        iu2 iu2VarB2 = b(this.a, childAt2);
                        if (iu2VarB2 != null) {
                            ziaVar2.w(MotionLayout.this.toRect(iu2VarB2), this.c, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.X1 != 0) {
                            Log.e(MotionLayout.j3, li3.getLocation() + "no widget for  " + li3.getName(childAt2) + " (" + childAt2.getClass().getName() + wja.d);
                        }
                    } else {
                        if (MotionLayout.this.M2) {
                            uih uihVar = MotionLayout.this.O2.get(childAt2);
                            MotionLayout motionLayout = MotionLayout.this;
                            ziaVar2.setStartState(uihVar, childAt2, motionLayout.N2, motionLayout.P2, MotionLayout.this.Q2);
                        }
                        if (this.d == null) {
                            iu2VarB = b(this.b, childAt2);
                            if (iu2VarB != null) {
                                ziaVar2.u(MotionLayout.this.toRect(iu2VarB), this.d, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                            } else if (MotionLayout.this.X1 != 0) {
                                Log.e(MotionLayout.j3, li3.getLocation() + "no widget for  " + li3.getName(childAt2) + " (" + childAt2.getClass().getName() + wja.d);
                            }
                        }
                    }
                    if (this.d == null) {
                        iu2VarB = b(this.b, childAt2);
                        if (iu2VarB != null) {
                            ziaVar2.u(MotionLayout.this.toRect(iu2VarB), this.d, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.X1 != 0) {
                            Log.e(MotionLayout.j3, li3.getLocation() + "no widget for  " + li3.getName(childAt2) + " (" + childAt2.getClass().getName() + wja.d);
                        }
                    }
                }
                i2++;
                sparseArray = sparseArray;
            }
            SparseArray sparseArray2 = sparseArray;
            int i3 = 0;
            while (i3 < childCount) {
                SparseArray sparseArray3 = sparseArray2;
                zia ziaVar3 = (zia) sparseArray3.get(iArr[i3]);
                int animateRelativeTo = ziaVar3.getAnimateRelativeTo();
                if (animateRelativeTo != -1) {
                    ziaVar3.setupRelative((zia) sparseArray3.get(animateRelativeTo));
                }
                i3++;
                sparseArray2 = sparseArray3;
            }
        }

        public void c(ju2 baseLayout, androidx.constraintlayout.widget.d start, androidx.constraintlayout.widget.d end) {
            this.c = start;
            this.d = end;
            this.a = new ju2();
            this.b = new ju2();
            this.a.setMeasurer(MotionLayout.this.c.getMeasurer());
            this.b.setMeasurer(MotionLayout.this.c.getMeasurer());
            this.a.removeAllChildren();
            this.b.removeAllChildren();
            a(MotionLayout.this.c, this.a);
            a(MotionLayout.this.c, this.b);
            if (MotionLayout.this.O1 > 0.5d) {
                if (start != null) {
                    setupConstraintWidget(this.a, start);
                }
                setupConstraintWidget(this.b, end);
            } else {
                setupConstraintWidget(this.b, end);
                if (start != null) {
                    setupConstraintWidget(this.a, start);
                }
            }
            this.a.setRtl(MotionLayout.this.e());
            this.a.updateHierarchy();
            this.b.setRtl(MotionLayout.this.e());
            this.b.updateHierarchy();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    ju2 ju2Var = this.a;
                    iu2.b bVar = iu2.b.WRAP_CONTENT;
                    ju2Var.setHorizontalDimensionBehaviour(bVar);
                    this.b.setHorizontalDimensionBehaviour(bVar);
                }
                if (layoutParams.height == -2) {
                    ju2 ju2Var2 = this.a;
                    iu2.b bVar2 = iu2.b.WRAP_CONTENT;
                    ju2Var2.setVerticalDimensionBehaviour(bVar2);
                    this.b.setVerticalDimensionBehaviour(bVar2);
                }
            }
        }

        public boolean isNotConfiguredWith(int startId, int endId) {
            return (startId == this.e && endId == this.f) ? false : true;
        }

        public void measure(int widthMeasureSpec, int heightMeasureSpec) {
            int mode = View.MeasureSpec.getMode(widthMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.D2 = mode;
            motionLayout.E2 = mode2;
            motionLayout.getOptimizationLevel();
            computeStartEndSize(widthMeasureSpec, heightMeasureSpec);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                computeStartEndSize(widthMeasureSpec, heightMeasureSpec);
                MotionLayout.this.z2 = this.a.getWidth();
                MotionLayout.this.A2 = this.a.getHeight();
                MotionLayout.this.B2 = this.b.getWidth();
                MotionLayout.this.C2 = this.b.getHeight();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.y2 = (motionLayout2.z2 == motionLayout2.B2 && motionLayout2.A2 == motionLayout2.C2) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i = motionLayout3.z2;
            int i2 = motionLayout3.A2;
            int i3 = motionLayout3.D2;
            if (i3 == Integer.MIN_VALUE || i3 == 0) {
                i = (int) (i + (motionLayout3.F2 * (motionLayout3.B2 - i)));
            }
            int i4 = i;
            int i5 = motionLayout3.E2;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                i2 = (int) (i2 + (motionLayout3.F2 * (motionLayout3.C2 - i2)));
            }
            MotionLayout.this.g(widthMeasureSpec, heightMeasureSpec, i4, i2, this.a.isWidthMeasuredTooSmall() || this.b.isWidthMeasuredTooSmall(), this.a.isHeightMeasuredTooSmall() || this.b.isHeightMeasuredTooSmall());
        }

        public void reEvaluateState() {
            measure(MotionLayout.this.H1, MotionLayout.this.I1);
            MotionLayout.this.setupMotionViews();
        }

        public void setMeasuredId(int startId, int endId) {
            this.e = startId;
            this.f = endId;
        }
    }

    public interface i {
        void addMovement(MotionEvent event);

        void clear();

        void computeCurrentVelocity(int units);

        void computeCurrentVelocity(int units, float maxVelocity);

        float getXVelocity();

        float getXVelocity(int id);

        float getYVelocity();

        float getYVelocity(int id);

        void recycle();
    }

    public class k {
        public float a = Float.NaN;
        public float b = Float.NaN;
        public int c = -1;
        public int d = -1;
        public final String e = "motion.progress";
        public final String f = "motion.velocity";
        public final String g = "motion.StartState";
        public final String h = "motion.EndState";

        public k() {
        }

        public void a() {
            int i = this.c;
            if (i != -1 || this.d != -1) {
                if (i == -1) {
                    MotionLayout.this.transitionToState(this.d);
                } else {
                    int i2 = this.d;
                    if (i2 == -1) {
                        MotionLayout.this.setState(i, -1, -1);
                    } else {
                        MotionLayout.this.setTransition(i, i2);
                    }
                }
                MotionLayout.this.setState(m.SETUP);
            }
            if (Float.isNaN(this.b)) {
                if (Float.isNaN(this.a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.a);
            } else {
                MotionLayout.this.setProgress(this.a, this.b);
                this.a = Float.NaN;
                this.b = Float.NaN;
                this.c = -1;
                this.d = -1;
            }
        }

        public Bundle getTransitionState() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.a);
            bundle.putFloat("motion.velocity", this.b);
            bundle.putInt("motion.StartState", this.c);
            bundle.putInt("motion.EndState", this.d);
            return bundle;
        }

        public void recordState() {
            this.d = MotionLayout.this.G1;
            this.c = MotionLayout.this.E1;
            this.b = MotionLayout.this.getVelocity();
            this.a = MotionLayout.this.getProgress();
        }

        public void setEndState(int endState) {
            this.d = endState;
        }

        public void setProgress(float progress) {
            this.a = progress;
        }

        public void setStartState(int startState) {
            this.c = startState;
        }

        public void setTransitionState(Bundle bundle) {
            this.a = bundle.getFloat("motion.progress");
            this.b = bundle.getFloat("motion.velocity");
            this.c = bundle.getInt("motion.StartState");
            this.d = bundle.getInt("motion.EndState");
        }

        public void setVelocity(float mVelocity) {
            this.b = mVelocity;
        }
    }

    public interface l {
        void onTransitionChange(MotionLayout motionLayout, int startId, int endId, float progress);

        void onTransitionCompleted(MotionLayout motionLayout, int currentId);

        void onTransitionStarted(MotionLayout motionLayout, int startId, int endId);

        void onTransitionTrigger(MotionLayout motionLayout, int triggerId, boolean positive, float progress);
    }

    public enum m {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(@kya Context context) {
        super(context);
        this.C1 = null;
        this.D1 = 0.0f;
        this.E1 = -1;
        this.F1 = -1;
        this.G1 = -1;
        this.H1 = 0;
        this.I1 = 0;
        this.J1 = true;
        this.K1 = new HashMap<>();
        this.L1 = 0L;
        this.M1 = 1.0f;
        this.N1 = 0.0f;
        this.O1 = 0.0f;
        this.Q1 = 0.0f;
        this.S1 = false;
        this.T1 = false;
        this.X1 = 0;
        this.Z1 = false;
        this.a2 = new rhf();
        this.b2 = new f();
        this.d2 = true;
        this.i2 = false;
        this.n2 = false;
        this.o2 = null;
        this.p2 = null;
        this.q2 = null;
        this.r2 = null;
        this.s2 = 0;
        this.t2 = -1L;
        this.u2 = 0.0f;
        this.v2 = 0;
        this.w2 = 0.0f;
        this.x2 = false;
        this.y2 = false;
        this.G2 = new od8();
        this.H2 = false;
        this.J2 = null;
        this.K2 = null;
        this.L2 = 0;
        this.M2 = false;
        this.N2 = 0;
        this.O2 = new HashMap<>();
        this.S2 = new Rect();
        this.T2 = false;
        this.U2 = m.UNDEFINED;
        this.V2 = new h();
        this.W2 = false;
        this.X2 = new RectF();
        this.Y2 = null;
        this.Z2 = null;
        this.a3 = new ArrayList<>();
        init(null);
    }

    private boolean callTransformedTouchEvent(View view, MotionEvent event, float offsetX, float offsetY) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            event.offsetLocation(offsetX, offsetY);
            boolean zOnTouchEvent = view.onTouchEvent(event);
            event.offsetLocation(-offsetX, -offsetY);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(event);
        motionEventObtain.offsetLocation(offsetX, offsetY);
        if (this.Z2 == null) {
            this.Z2 = new Matrix();
        }
        matrix.invert(this.Z2);
        motionEventObtain.transform(this.Z2);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    private void checkStructure() {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            Log.e(j3, "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int iV = bVar.v();
        androidx.constraintlayout.motion.widget.b bVar2 = this.A1;
        checkStructure(iV, bVar2.h(bVar2.v()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        for (androidx.constraintlayout.motion.widget.b.C0119b c0119b : this.A1.getDefinedTransitions()) {
            androidx.constraintlayout.motion.widget.b.C0119b c0119b2 = this.A1.c;
            checkStructure(c0119b);
            int startConstraintSetId = c0119b.getStartConstraintSetId();
            int endConstraintSetId = c0119b.getEndConstraintSetId();
            String name = li3.getName(getContext(), startConstraintSetId);
            String name2 = li3.getName(getContext(), endConstraintSetId);
            if (sparseIntArray.get(startConstraintSetId) == endConstraintSetId) {
                Log.e(j3, "CHECK: two transitions with the same start and end " + name + "->" + name2);
            }
            if (sparseIntArray2.get(endConstraintSetId) == startConstraintSetId) {
                Log.e(j3, "CHECK: you can't have reverse transitions" + name + "->" + name2);
            }
            sparseIntArray.put(startConstraintSetId, endConstraintSetId);
            sparseIntArray2.put(endConstraintSetId, startConstraintSetId);
            if (this.A1.h(startConstraintSetId) == null) {
                Log.e(j3, " no such constraintSetStart " + name);
            }
            if (this.A1.h(endConstraintSetId) == null) {
                Log.e(j3, " no such constraintSetEnd " + name);
            }
        }
    }

    private void computeCurrentPositions() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            zia ziaVar = this.K1.get(childAt);
            if (ziaVar != null) {
                ziaVar.v(childAt);
            }
        }
    }

    @nrf({"LogConditional"})
    private void debugPos() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            StringBuilder sb = new StringBuilder();
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append(li3.getLocation());
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append(li3.getName(this));
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append(li3.getName(getContext(), this.F1));
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append(li3.getName(childAt));
            sb.append(childAt.getLeft());
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append(childAt.getTop());
        }
    }

    private void evaluateLayout() {
        boolean z;
        float fSignum = Math.signum(this.Q1 - this.O1);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.B1;
        float interpolation = this.O1 + (!(interpolator instanceof rhf) ? (((nanoTime - this.P1) * fSignum) * 1.0E-9f) / this.M1 : 0.0f);
        if (this.R1) {
            interpolation = this.Q1;
        }
        if ((fSignum <= 0.0f || interpolation < this.Q1) && (fSignum > 0.0f || interpolation > this.Q1)) {
            z = false;
        } else {
            interpolation = this.Q1;
            z = true;
        }
        if (interpolator != null && !z) {
            interpolation = this.Z1 ? interpolator.getInterpolation((nanoTime - this.L1) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.Q1) || (fSignum <= 0.0f && interpolation <= this.Q1)) {
            interpolation = this.Q1;
        }
        this.F2 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.C1;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            zia ziaVar = this.K1.get(childAt);
            if (ziaVar != null) {
                ziaVar.p(childAt, interpolation, nanoTime2, this.G2);
            }
        }
        if (this.y2) {
            requestLayout();
        }
    }

    private void fireTransitionChange() {
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        if ((this.U1 == null && ((copyOnWriteArrayList = this.r2) == null || copyOnWriteArrayList.isEmpty())) || this.w2 == this.N1) {
            return;
        }
        if (this.v2 != -1) {
            l lVar = this.U1;
            if (lVar != null) {
                lVar.onTransitionStarted(this, this.E1, this.G1);
            }
            CopyOnWriteArrayList<l> copyOnWriteArrayList2 = this.r2;
            if (copyOnWriteArrayList2 != null) {
                Iterator<l> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionStarted(this, this.E1, this.G1);
                }
            }
            this.x2 = true;
        }
        this.v2 = -1;
        float f2 = this.N1;
        this.w2 = f2;
        l lVar2 = this.U1;
        if (lVar2 != null) {
            lVar2.onTransitionChange(this, this.E1, this.G1, f2);
        }
        CopyOnWriteArrayList<l> copyOnWriteArrayList3 = this.r2;
        if (copyOnWriteArrayList3 != null) {
            Iterator<l> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionChange(this, this.E1, this.G1, this.N1);
            }
        }
        this.x2 = true;
    }

    private void fireTransitionStarted(MotionLayout motionLayout, int mBeginState, int mEndState) {
        l lVar = this.U1;
        if (lVar != null) {
            lVar.onTransitionStarted(this, mBeginState, mEndState);
        }
        CopyOnWriteArrayList<l> copyOnWriteArrayList = this.r2;
        if (copyOnWriteArrayList != null) {
            Iterator<l> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().onTransitionStarted(motionLayout, mBeginState, mEndState);
            }
        }
    }

    private boolean handlesTouchEvent(float x, float y, View view, MotionEvent event) {
        boolean z;
        if (!(view instanceof ViewGroup)) {
            z = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (handlesTouchEvent((childAt.getLeft() + x) - view.getScrollX(), (childAt.getTop() + y) - view.getScrollY(), childAt, event)) {
                z = true;
                break;
            }
            childCount--;
        }
        if (!z) {
            this.X2.set(x, y, (view.getRight() + x) - view.getLeft(), (view.getBottom() + y) - view.getTop());
            if ((event.getAction() != 0 || this.X2.contains(event.getX(), event.getY())) && callTransformedTouchEvent(view, event, -x, -y)) {
                return true;
            }
        }
        return z;
    }

    private void init(AttributeSet attrs) {
        androidx.constraintlayout.motion.widget.b bVar;
        l3 = isInEditMode();
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == R.styleable.MotionLayout_layoutDescription) {
                    this.A1 = new androidx.constraintlayout.motion.widget.b(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == R.styleable.MotionLayout_currentState) {
                    this.F1 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == R.styleable.MotionLayout_motionProgress) {
                    this.Q1 = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.S1 = true;
                } else if (index == R.styleable.MotionLayout_applyMotionScene) {
                    z = typedArrayObtainStyledAttributes.getBoolean(index, z);
                } else if (index == R.styleable.MotionLayout_showPaths) {
                    if (this.X1 == 0) {
                        this.X1 = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == R.styleable.MotionLayout_motionDebug) {
                    this.X1 = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.A1 == null) {
                Log.e(j3, "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.A1 = null;
            }
        }
        if (this.X1 != 0) {
            checkStructure();
        }
        if (this.F1 != -1 || (bVar = this.A1) == null) {
            return;
        }
        this.F1 = bVar.v();
        this.E1 = this.A1.v();
        this.G1 = this.A1.j();
    }

    private void processTransitionCompleted() {
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        if (this.U1 == null && ((copyOnWriteArrayList = this.r2) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.x2 = false;
        for (Integer num : this.a3) {
            l lVar = this.U1;
            if (lVar != null) {
                lVar.onTransitionCompleted(this, num.intValue());
            }
            CopyOnWriteArrayList<l> copyOnWriteArrayList2 = this.r2;
            if (copyOnWriteArrayList2 != null) {
                Iterator<l> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionCompleted(this, num.intValue());
                }
            }
        }
        this.a3.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMotionViews() {
        int childCount = getChildCount();
        this.V2.build();
        this.S1 = true;
        SparseArray sparseArray = new SparseArray();
        int i2 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            sparseArray.put(childAt.getId(), this.K1.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iGatPathMotionArc = this.A1.gatPathMotionArc();
        if (iGatPathMotionArc != -1) {
            for (int i5 = 0; i5 < childCount; i5++) {
                zia ziaVar = this.K1.get(getChildAt(i5));
                if (ziaVar != null) {
                    ziaVar.setPathMotionArc(iGatPathMotionArc);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.K1.size()];
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            zia ziaVar2 = this.K1.get(getChildAt(i7));
            if (ziaVar2.getAnimateRelativeTo() != -1) {
                sparseBooleanArray.put(ziaVar2.getAnimateRelativeTo(), true);
                iArr[i6] = ziaVar2.getAnimateRelativeTo();
                i6++;
            }
        }
        if (this.q2 != null) {
            for (int i8 = 0; i8 < i6; i8++) {
                zia ziaVar3 = this.K1.get(findViewById(iArr[i8]));
                if (ziaVar3 != null) {
                    this.A1.getKeyFrames(ziaVar3);
                }
            }
            Iterator<MotionHelper> it = this.q2.iterator();
            while (it.hasNext()) {
                it.next().onPreSetup(this, this.K1);
            }
            for (int i9 = 0; i9 < i6; i9++) {
                zia ziaVar4 = this.K1.get(findViewById(iArr[i9]));
                if (ziaVar4 != null) {
                    ziaVar4.setup(width, height, this.M1, getNanoTime());
                }
            }
        } else {
            for (int i10 = 0; i10 < i6; i10++) {
                zia ziaVar5 = this.K1.get(findViewById(iArr[i10]));
                if (ziaVar5 != null) {
                    this.A1.getKeyFrames(ziaVar5);
                    ziaVar5.setup(width, height, this.M1, getNanoTime());
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            zia ziaVar6 = this.K1.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && ziaVar6 != null) {
                this.A1.getKeyFrames(ziaVar6);
                ziaVar6.setup(width, height, this.M1, getNanoTime());
            }
        }
        float staggered = this.A1.getStaggered();
        if (staggered != 0.0f) {
            boolean z = ((double) staggered) < 0.0d;
            float fAbs = Math.abs(staggered);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i12 = 0; i12 < childCount; i12++) {
                zia ziaVar7 = this.K1.get(getChildAt(i12));
                if (!Float.isNaN(ziaVar7.m)) {
                    for (int i13 = 0; i13 < childCount; i13++) {
                        zia ziaVar8 = this.K1.get(getChildAt(i13));
                        if (!Float.isNaN(ziaVar8.m)) {
                            fMin = Math.min(fMin, ziaVar8.m);
                            fMax = Math.max(fMax, ziaVar8.m);
                        }
                    }
                    while (i2 < childCount) {
                        zia ziaVar9 = this.K1.get(getChildAt(i2));
                        if (!Float.isNaN(ziaVar9.m)) {
                            ziaVar9.o = 1.0f / (1.0f - fAbs);
                            if (z) {
                                ziaVar9.n = fAbs - (((fMax - ziaVar9.m) / (fMax - fMin)) * fAbs);
                            } else {
                                ziaVar9.n = fAbs - (((ziaVar9.m - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i2++;
                    }
                    return;
                }
                float finalX = ziaVar7.getFinalX();
                float finalY = ziaVar7.getFinalY();
                float f2 = z ? finalY - finalX : finalY + finalX;
                fMin2 = Math.min(fMin2, f2);
                fMax2 = Math.max(fMax2, f2);
            }
            while (i2 < childCount) {
                zia ziaVar10 = this.K1.get(getChildAt(i2));
                float finalX2 = ziaVar10.getFinalX();
                float finalY2 = ziaVar10.getFinalY();
                float f4 = z ? finalY2 - finalX2 : finalY2 + finalX2;
                ziaVar10.o = 1.0f / (1.0f - fAbs);
                ziaVar10.n = fAbs - (((f4 - fMin2) * fAbs) / (fMax2 - fMin2));
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect toRect(iu2 cw) {
        this.S2.top = cw.getY();
        this.S2.left = cw.getX();
        Rect rect = this.S2;
        int width = cw.getWidth();
        Rect rect2 = this.S2;
        rect.right = width + rect2.left;
        int height = cw.getHeight();
        Rect rect3 = this.S2;
        rect2.bottom = height + rect3.top;
        return rect3;
    }

    private static boolean willJump(float velocity, float position, float maxAcceleration) {
        if (velocity > 0.0f) {
            float f2 = velocity / maxAcceleration;
            return position + ((velocity * f2) - (((maxAcceleration * f2) * f2) / 2.0f)) > 1.0f;
        }
        float f4 = (-velocity) / maxAcceleration;
        return position + ((velocity * f4) + (((maxAcceleration * f4) * f4) / 2.0f)) < 0.0f;
    }

    public void H(float position) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            return;
        }
        float f2 = this.O1;
        float f4 = this.N1;
        if (f2 != f4 && this.R1) {
            this.O1 = f4;
        }
        float f5 = this.O1;
        if (f5 == position) {
            return;
        }
        this.Z1 = false;
        this.Q1 = position;
        this.M1 = bVar.getDuration() / 1000.0f;
        setProgress(this.Q1);
        this.B1 = null;
        this.C1 = this.A1.getInterpolator();
        this.R1 = false;
        this.L1 = getNanoTime();
        this.S1 = true;
        this.N1 = f5;
        this.O1 = f5;
        invalidate();
    }

    public void I(boolean disable) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            return;
        }
        bVar.disableAutoTransition(disable);
    }

    public void J(boolean start) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            zia ziaVar = this.K1.get(getChildAt(i2));
            if (ziaVar != null) {
                ziaVar.h(start);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01be  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:143:0x0222  */
    /* JADX WARN: Code duplicated, block: B:180:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ab, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x0138  */
    /* JADX WARN: Code duplicated, block: B:89:0x014f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Code duplicated, block: B:93:0x0159  */
    /* JADX WARN: Code duplicated, block: B:96:0x0170  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    public void K(boolean force) {
        boolean z;
        char c2;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i2;
        int i4;
        int i5;
        int i6;
        View childAt;
        zia ziaVar;
        boolean z2;
        if (this.P1 == -1) {
            this.P1 = getNanoTime();
        }
        float f2 = this.O1;
        if (f2 > 0.0f && f2 < 1.0f) {
            this.F1 = -1;
        }
        boolean z3 = false;
        if (this.n2 || (this.S1 && (force || this.Q1 != f2))) {
            float fSignum = Math.signum(this.Q1 - f2);
            long nanoTime2 = getNanoTime();
            Interpolator interpolator3 = this.B1;
            float f4 = !(interpolator3 instanceof ija) ? (((nanoTime2 - this.P1) * fSignum) * 1.0E-9f) / this.M1 : 0.0f;
            float f5 = this.O1 + f4;
            if (this.R1) {
                f5 = this.Q1;
            }
            if ((fSignum <= 0.0f || f5 < this.Q1) && (fSignum > 0.0f || f5 > this.Q1)) {
                z = false;
            } else {
                f5 = this.Q1;
                this.S1 = false;
                z = true;
            }
            this.O1 = f5;
            this.N1 = f5;
            this.P1 = nanoTime2;
            if (interpolator3 == null || z) {
                this.D1 = f4;
            } else {
                if (this.Z1) {
                    float interpolation2 = interpolator3.getInterpolation((nanoTime2 - this.L1) * 1.0E-9f);
                    Interpolator interpolator4 = this.B1;
                    rhf rhfVar = this.a2;
                    c2 = interpolator4 == rhfVar ? rhfVar.isStopped() ? (char) 2 : (char) 1 : (char) 0;
                    this.O1 = interpolation2;
                    this.P1 = nanoTime2;
                    Interpolator interpolator5 = this.B1;
                    if (interpolator5 instanceof ija) {
                        float velocity = ((ija) interpolator5).getVelocity();
                        this.D1 = velocity;
                        if (Math.abs(velocity) * this.M1 <= 1.0E-5f && c2 == 2) {
                            this.S1 = false;
                        }
                        if (velocity > 0.0f && interpolation2 >= 1.0f) {
                            this.O1 = 1.0f;
                            this.S1 = false;
                            interpolation2 = 1.0f;
                        }
                        if (velocity >= 0.0f || interpolation2 > 0.0f) {
                            f5 = interpolation2;
                        } else {
                            this.O1 = 0.0f;
                            this.S1 = false;
                            f5 = 0.0f;
                        }
                    } else {
                        f5 = interpolation2;
                    }
                } else {
                    float interpolation3 = interpolator3.getInterpolation(f5);
                    Interpolator interpolator6 = this.B1;
                    if (interpolator6 instanceof ija) {
                        this.D1 = ((ija) interpolator6).getVelocity();
                    } else {
                        this.D1 = ((interpolator6.getInterpolation(f5 + f4) - interpolation3) * fSignum) / f4;
                    }
                    f5 = interpolation3;
                }
                if (Math.abs(this.D1) > 1.0E-5f) {
                    setState(m.MOVING);
                }
                if (c2 != 1) {
                    if ((fSignum <= 0.0f && f5 >= this.Q1) || (fSignum <= 0.0f && f5 <= this.Q1)) {
                        f5 = this.Q1;
                        this.S1 = false;
                    }
                    if (f5 < 1.0f || f5 <= 0.0f) {
                        this.S1 = false;
                        setState(m.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.n2 = false;
                nanoTime = getNanoTime();
                this.F2 = f5;
                interpolator = this.C1;
                if (interpolator == null) {
                    interpolation = f5;
                } else {
                    interpolation = interpolator.getInterpolation(f5);
                }
                interpolator2 = this.C1;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.M1) + f5);
                    this.D1 = interpolation4;
                    this.D1 = interpolation4 - this.C1.getInterpolation(f5);
                }
                for (i2 = 0; i2 < childCount; i2++) {
                    childAt = getChildAt(i2);
                    ziaVar = this.K1.get(childAt);
                    if (ziaVar != null) {
                        this.n2 = ziaVar.p(childAt, interpolation, nanoTime, this.G2) | this.n2;
                    }
                }
                boolean z4 = (fSignum <= 0.0f && f5 >= this.Q1) || (fSignum <= 0.0f && f5 <= this.Q1);
                if (!this.n2 && !this.S1 && z4) {
                    setState(m.FINISHED);
                }
                if (this.y2) {
                    requestLayout();
                }
                this.n2 = (!z4) | this.n2;
                if (f5 <= 0.0f && (i6 = this.E1) != -1 && this.F1 != i6) {
                    this.F1 = i6;
                    this.A1.h(i6).applyCustomAttributes(this);
                    setState(m.FINISHED);
                    z3 = true;
                }
                if (f5 >= 1.0d) {
                    i4 = this.F1;
                    i5 = this.G1;
                    if (i4 != i5) {
                        this.F1 = i5;
                        this.A1.h(i5).applyCustomAttributes(this);
                        setState(m.FINISHED);
                        z3 = true;
                    }
                }
                if (!this.n2 || this.S1) {
                    invalidate();
                } else if ((fSignum > 0.0f && f5 == 1.0f) || (fSignum < 0.0f && f5 == 0.0f)) {
                    setState(m.FINISHED);
                }
                if (!this.n2 && !this.S1 && ((fSignum > 0.0f && f5 == 1.0f) || (fSignum < 0.0f && f5 == 0.0f))) {
                    R();
                }
            }
            c2 = 0;
            if (Math.abs(this.D1) > 1.0E-5f) {
                setState(m.MOVING);
            }
            if (c2 != 1) {
                if (fSignum <= 0.0f) {
                    f5 = this.Q1;
                    this.S1 = false;
                } else {
                    f5 = this.Q1;
                    this.S1 = false;
                }
                if (f5 < 1.0f) {
                    this.S1 = false;
                    setState(m.FINISHED);
                } else {
                    this.S1 = false;
                    setState(m.FINISHED);
                }
            }
            childCount = getChildCount();
            this.n2 = false;
            nanoTime = getNanoTime();
            this.F2 = f5;
            interpolator = this.C1;
            if (interpolator == null) {
                interpolation = f5;
            } else {
                interpolation = interpolator.getInterpolation(f5);
            }
            interpolator2 = this.C1;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.M1) + f5);
                this.D1 = interpolation5;
                this.D1 = interpolation5 - this.C1.getInterpolation(f5);
            }
            while (i2 < childCount) {
                childAt = getChildAt(i2);
                ziaVar = this.K1.get(childAt);
                if (ziaVar != null) {
                    this.n2 = ziaVar.p(childAt, interpolation, nanoTime, this.G2) | this.n2;
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.n2) {
                setState(m.FINISHED);
            }
            if (this.y2) {
                requestLayout();
            }
            this.n2 = (!z4) | this.n2;
            if (f5 <= 0.0f) {
                this.F1 = i6;
                this.A1.h(i6).applyCustomAttributes(this);
                setState(m.FINISHED);
                z3 = true;
            }
            if (f5 >= 1.0d) {
                i4 = this.F1;
                i5 = this.G1;
                if (i4 != i5) {
                    this.F1 = i5;
                    this.A1.h(i5).applyCustomAttributes(this);
                    setState(m.FINISHED);
                    z3 = true;
                }
            }
            if (this.n2) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.n2) {
                R();
            }
        }
        float f6 = this.O1;
        if (f6 < 1.0f) {
            if (f6 <= 0.0f) {
                int i7 = this.F1;
                int i8 = this.E1;
                z2 = i7 == i8 ? z3 : true;
                this.F1 = i8;
            }
            this.W2 |= z3;
            if (z3 && !this.H2) {
                requestLayout();
            }
            this.N1 = this.O1;
        }
        int i9 = this.F1;
        int i10 = this.G1;
        z2 = i9 == i10 ? z3 : true;
        this.F1 = i10;
        z3 = z2;
        this.W2 |= z3;
        if (z3) {
            requestLayout();
        }
        this.N1 = this.O1;
    }

    public void L() {
        int iIntValue;
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        if ((this.U1 != null || ((copyOnWriteArrayList = this.r2) != null && !copyOnWriteArrayList.isEmpty())) && this.v2 == -1) {
            this.v2 = this.F1;
            if (this.a3.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.a3;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i2 = this.F1;
            if (iIntValue != i2 && i2 != -1) {
                this.a3.add(Integer.valueOf(i2));
            }
        }
        processTransitionCompleted();
        Runnable runnable = this.J2;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.K2;
        if (iArr == null || this.L2 <= 0) {
            return;
        }
        transitionToState(iArr[0]);
        int[] iArr2 = this.K2;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.L2--;
    }

    public void M(int mTouchAnchorId, float pos, float locationX, float locationY, float[] mAnchorDpDt) {
        String resourceName;
        HashMap<View, zia> map = this.K1;
        View viewById = getViewById(mTouchAnchorId);
        zia ziaVar = map.get(viewById);
        if (ziaVar != null) {
            ziaVar.j(pos, locationX, locationY, mAnchorDpDt);
            float y = viewById.getY();
            this.V1 = pos;
            this.W1 = y;
            return;
        }
        if (viewById == null) {
            resourceName = "" + mTouchAnchorId;
        } else {
            resourceName = viewById.getContext().getResources().getResourceName(mTouchAnchorId);
        }
        Log.w(j3, "WARNING could not find view id " + resourceName);
    }

    public String N(int id) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            return null;
        }
        return bVar.lookUpConstraintName(id);
    }

    public zia O(int mTouchAnchorId) {
        return this.K1.get(findViewById(mTouchAnchorId));
    }

    public int P(String id) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            return 0;
        }
        return bVar.lookUpConstraintId(id);
    }

    public i Q() {
        return j.obtain();
    }

    public void R() {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            return;
        }
        if (bVar.f(this, this.F1)) {
            requestLayout();
            return;
        }
        int i2 = this.F1;
        if (i2 != -1) {
            this.A1.addOnClickListeners(this, i2);
        }
        if (this.A1.F()) {
            this.A1.E();
        }
    }

    public void addTransitionListener(l listener) {
        if (this.r2 == null) {
            this.r2 = new CopyOnWriteArrayList<>();
        }
        this.r2.add(listener);
    }

    public boolean applyViewTransition(int viewTransitionId, zia motionController) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null) {
            return bVar.applyViewTransition(viewTransitionId, motionController);
        }
        return false;
    }

    public androidx.constraintlayout.widget.d cloneConstraintSet(int id) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            return null;
        }
        androidx.constraintlayout.widget.d dVarH = bVar.h(id);
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.clone(dVarH);
        return dVar;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        androidx.constraintlayout.motion.widget.g gVar;
        ArrayList<MotionHelper> arrayList = this.q2;
        if (arrayList != null) {
            Iterator<MotionHelper> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onPreDraw(canvas);
            }
        }
        K(false);
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null && (gVar = bVar.s) != null) {
            gVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.A1 == null) {
            return;
        }
        if ((this.X1 & 1) == 1 && !isInEditMode()) {
            this.s2++;
            long nanoTime = getNanoTime();
            long j2 = this.t2;
            if (j2 != -1) {
                long j4 = nanoTime - j2;
                if (j4 > 200000000) {
                    this.u2 = ((int) ((this.s2 / (j4 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.s2 = 0;
                    this.t2 = nanoTime;
                }
            } else {
                this.t2 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            String str = this.u2 + " fps " + li3.getState(this, this.E1) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(li3.getState(this, this.G1));
            sb.append(" (progress: ");
            sb.append(progress);
            sb.append(" ) state=");
            int i2 = this.F1;
            sb.append(i2 == -1 ? "undefined" : li3.getState(this, i2));
            String string = sb.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.X1 > 1) {
            if (this.Y1 == null) {
                this.Y1 = new g();
            }
            this.Y1.draw(canvas, this.K1, this.A1.getDuration(), this.X1);
        }
        ArrayList<MotionHelper> arrayList2 = this.q2;
        if (arrayList2 != null) {
            Iterator<MotionHelper> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().onPostDraw(canvas);
            }
        }
    }

    public void enableTransition(int transitionID, boolean enable) {
        androidx.constraintlayout.motion.widget.b.C0119b transition = getTransition(transitionID);
        if (enable) {
            transition.setEnabled(true);
            return;
        }
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (transition == bVar.c) {
            for (androidx.constraintlayout.motion.widget.b.C0119b c0119b : bVar.getTransitionsWithState(this.F1)) {
                if (c0119b.isEnabled()) {
                    this.A1.c = c0119b;
                    break;
                }
            }
        }
        transition.setEnabled(false);
    }

    public void enableViewTransition(int viewTransitionId, boolean enable) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null) {
            bVar.enableViewTransition(viewTransitionId, enable);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void f(int id) {
        this.L = null;
    }

    public void fireTrigger(int triggerId, boolean positive, float progress) {
        l lVar = this.U1;
        if (lVar != null) {
            lVar.onTransitionTrigger(this, triggerId, positive, progress);
        }
        CopyOnWriteArrayList<l> copyOnWriteArrayList = this.r2;
        if (copyOnWriteArrayList != null) {
            Iterator<l> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().onTransitionTrigger(this, triggerId, positive, progress);
            }
        }
    }

    public androidx.constraintlayout.widget.d getConstraintSet(int id) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            return null;
        }
        return bVar.h(id);
    }

    public int[] getConstraintSetIds() {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            return null;
        }
        return bVar.getConstraintSetIds();
    }

    public int getCurrentState() {
        return this.F1;
    }

    public void getDebugMode(boolean showPaths) {
        this.X1 = showPaths ? 2 : 1;
        invalidate();
    }

    public ArrayList<androidx.constraintlayout.motion.widget.b.C0119b> getDefinedTransitions() {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            return null;
        }
        return bVar.getDefinedTransitions();
    }

    public u04 getDesignTool() {
        if (this.c2 == null) {
            this.c2 = new u04(this);
        }
        return this.c2;
    }

    public int getEndState() {
        return this.G1;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.O1;
    }

    public androidx.constraintlayout.motion.widget.b getScene() {
        return this.A1;
    }

    public int getStartState() {
        return this.E1;
    }

    public float getTargetPosition() {
        return this.Q1;
    }

    public androidx.constraintlayout.motion.widget.b.C0119b getTransition(int id) {
        return this.A1.getTransitionById(id);
    }

    public Bundle getTransitionState() {
        if (this.I2 == null) {
            this.I2 = new k();
        }
        this.I2.recordState();
        return this.I2.getTransitionState();
    }

    public long getTransitionTimeMs() {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null) {
            this.M1 = bVar.getDuration() / 1000.0f;
        }
        return (long) (this.M1 * 1000.0f);
    }

    public float getVelocity() {
        return this.D1;
    }

    public void getViewVelocity(View view, float posOnViewX, float posOnViewY, float[] returnVelocity, int type) {
        float interpolation;
        float velocity = this.D1;
        float f2 = this.O1;
        if (this.B1 != null) {
            float fSignum = Math.signum(this.Q1 - f2);
            float interpolation2 = this.B1.getInterpolation(this.O1 + 1.0E-5f);
            interpolation = this.B1.getInterpolation(this.O1);
            velocity = (fSignum * ((interpolation2 - interpolation) / 1.0E-5f)) / this.M1;
        } else {
            interpolation = f2;
        }
        Interpolator interpolator = this.B1;
        if (interpolator instanceof ija) {
            velocity = ((ija) interpolator).getVelocity();
        }
        zia ziaVar = this.K1.get(view);
        if ((type & 1) == 0) {
            ziaVar.o(interpolation, view.getWidth(), view.getHeight(), posOnViewX, posOnViewY, returnVelocity);
        } else {
            ziaVar.j(interpolation, posOnViewX, posOnViewY, returnVelocity);
        }
        if (type < 2) {
            returnVelocity[0] = returnVelocity[0] * velocity;
            returnVelocity[1] = returnVelocity[1] * velocity;
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    public boolean isDelayedApplicationOfInitialState() {
        return this.T2;
    }

    public boolean isInRotation() {
        return this.M2;
    }

    public boolean isInteractionEnabled() {
        return this.J1;
    }

    public boolean isViewTransitionEnabled(int viewTransitionId) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null) {
            return bVar.isViewTransitionEnabled(viewTransitionId);
        }
        return false;
    }

    public void jumpToState(int id) {
        if (!isAttachedToWindow()) {
            this.F1 = id;
        }
        if (this.E1 == id) {
            setProgress(0.0f);
        } else if (this.G1 == id) {
            setProgress(1.0f);
        } else {
            setTransition(id, id);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int motionScene) {
        androidx.constraintlayout.motion.widget.b.C0119b c0119b;
        if (motionScene == 0) {
            this.A1 = null;
            return;
        }
        try {
            androidx.constraintlayout.motion.widget.b bVar = new androidx.constraintlayout.motion.widget.b(getContext(), this, motionScene);
            this.A1 = bVar;
            if (this.F1 == -1) {
                this.F1 = bVar.v();
                this.E1 = this.A1.v();
                this.G1 = this.A1.j();
            }
            if (!isAttachedToWindow()) {
                this.A1 = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.R2 = display == null ? 0 : display.getRotation();
                androidx.constraintlayout.motion.widget.b bVar2 = this.A1;
                if (bVar2 != null) {
                    androidx.constraintlayout.widget.d dVarH = bVar2.h(this.F1);
                    this.A1.C(this);
                    ArrayList<MotionHelper> arrayList = this.q2;
                    if (arrayList != null) {
                        Iterator<MotionHelper> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().onFinishedMotionScene(this);
                        }
                    }
                    if (dVarH != null) {
                        dVarH.applyTo(this);
                    }
                    this.E1 = this.F1;
                }
                R();
                k kVar = this.I2;
                if (kVar != null) {
                    if (this.T2) {
                        post(new a());
                        return;
                    } else {
                        kVar.a();
                        return;
                    }
                }
                androidx.constraintlayout.motion.widget.b bVar3 = this.A1;
                if (bVar3 == null || (c0119b = bVar3.c) == null || c0119b.getAutoTransition() != 4) {
                    return;
                }
                transitionToEnd();
                setState(m.SETUP);
                setState(m.MOVING);
            } catch (Exception e2) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e2);
            }
        } catch (Exception e4) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        androidx.constraintlayout.motion.widget.b.C0119b c0119b;
        int i2;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.R2 = display.getRotation();
        }
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null && (i2 = this.F1) != -1) {
            androidx.constraintlayout.widget.d dVarH = bVar.h(i2);
            this.A1.C(this);
            ArrayList<MotionHelper> arrayList = this.q2;
            if (arrayList != null) {
                Iterator<MotionHelper> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onFinishedMotionScene(this);
                }
            }
            if (dVarH != null) {
                dVarH.applyTo(this);
            }
            this.E1 = this.F1;
        }
        R();
        k kVar = this.I2;
        if (kVar != null) {
            if (this.T2) {
                post(new d());
                return;
            } else {
                kVar.a();
                return;
            }
        }
        androidx.constraintlayout.motion.widget.b bVar2 = this.A1;
        if (bVar2 == null || (c0119b = bVar2.c) == null || c0119b.getAutoTransition() != 4) {
            return;
        }
        transitionToEnd();
        setState(m.SETUP);
        setState(m.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        androidx.constraintlayout.motion.widget.c touchResponse;
        int iH;
        RectF rectFG;
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null && this.J1) {
            androidx.constraintlayout.motion.widget.g gVar = bVar.s;
            if (gVar != null) {
                gVar.j(event);
            }
            androidx.constraintlayout.motion.widget.b.C0119b c0119b = this.A1.c;
            if (c0119b != null && c0119b.isEnabled() && (touchResponse = c0119b.getTouchResponse()) != null && ((event.getAction() != 0 || (rectFG = touchResponse.g(this, new RectF())) == null || rectFG.contains(event.getX(), event.getY())) && (iH = touchResponse.h()) != -1)) {
                View view = this.Y2;
                if (view == null || view.getId() != iH) {
                    this.Y2 = findViewById(iH);
                }
                View view2 = this.Y2;
                if (view2 != null) {
                    this.X2.set(view2.getLeft(), this.Y2.getTop(), this.Y2.getRight(), this.Y2.getBottom());
                    if (this.X2.contains(event.getX(), event.getY()) && !handlesTouchEvent(this.Y2.getLeft(), this.Y2.getTop(), this.Y2, event)) {
                        return onTouchEvent(event);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        this.H2 = true;
        try {
            if (this.A1 == null) {
                super.onLayout(changed, left, top, right, bottom);
                return;
            }
            int i2 = right - left;
            int i4 = bottom - top;
            if (this.g2 != i2 || this.h2 != i4) {
                rebuildScene();
                K(true);
            }
            this.g2 = i2;
            this.h2 = i4;
            this.e2 = i2;
            this.f2 = i4;
        } finally {
            this.H2 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.A1 == null) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        boolean z = false;
        boolean z2 = (this.H1 == widthMeasureSpec && this.I1 == heightMeasureSpec) ? false : true;
        if (this.W2) {
            this.W2 = false;
            R();
            processTransitionCompleted();
            z2 = true;
        }
        if (this.C) {
            z2 = true;
        }
        this.H1 = widthMeasureSpec;
        this.I1 = heightMeasureSpec;
        int iV = this.A1.v();
        int iJ = this.A1.j();
        if ((z2 || this.V2.isNotConfiguredWith(iV, iJ)) && this.E1 != -1) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            this.V2.c(this.c, this.A1.h(iV), this.A1.h(iJ));
            this.V2.reEvaluateState();
            this.V2.setMeasuredId(iV, iJ);
        } else {
            if (z2) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            }
            z = true;
        }
        if (this.y2 || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int width = this.c.getWidth() + getPaddingLeft() + getPaddingRight();
            int height = this.c.getHeight() + paddingTop;
            int i2 = this.D2;
            if (i2 == Integer.MIN_VALUE || i2 == 0) {
                int i4 = this.z2;
                width = (int) (i4 + (this.F2 * (this.B2 - i4)));
                requestLayout();
            }
            int i5 = this.E2;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.A2;
                height = (int) (i6 + (this.F2 * (this.C2 - i6)));
                requestLayout();
            }
            setMeasuredDimension(width, height);
        }
        evaluateLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedFling(@kya View target, float velocityX, float velocityY, boolean consumed) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedPreFling(@kya View target, float velocityX, float velocityY) {
        return false;
    }

    @Override // defpackage.aua
    public void onNestedPreScroll(@kya View target, int dx, int dy, @kya int[] consumed, int type) {
        androidx.constraintlayout.motion.widget.b.C0119b c0119b;
        androidx.constraintlayout.motion.widget.c touchResponse;
        int iH;
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null || (c0119b = bVar.c) == null || !c0119b.isEnabled()) {
            return;
        }
        int i2 = -1;
        if (!c0119b.isEnabled() || (touchResponse = c0119b.getTouchResponse()) == null || (iH = touchResponse.h()) == -1 || target.getId() == iH) {
            if (bVar.o()) {
                androidx.constraintlayout.motion.widget.c touchResponse2 = c0119b.getTouchResponse();
                if (touchResponse2 != null && (touchResponse2.getFlags() & 4) != 0) {
                    i2 = dy;
                }
                float f2 = this.N1;
                if ((f2 == 1.0f || f2 == 0.0f) && target.canScrollVertically(i2)) {
                    return;
                }
            }
            if (c0119b.getTouchResponse() != null && (c0119b.getTouchResponse().getFlags() & 1) != 0) {
                float fP = bVar.p(dx, dy);
                float f4 = this.O1;
                if ((f4 <= 0.0f && fP < 0.0f) || (f4 >= 1.0f && fP > 0.0f)) {
                    target.setNestedScrollingEnabled(false);
                    target.post(new c(this, target));
                    return;
                }
            }
            float f5 = this.N1;
            long nanoTime = getNanoTime();
            float f6 = dx;
            this.j2 = f6;
            float f7 = dy;
            this.k2 = f7;
            this.m2 = (float) ((nanoTime - this.l2) * 1.0E-9d);
            this.l2 = nanoTime;
            bVar.z(f6, f7);
            if (f5 != this.N1) {
                consumed[0] = dx;
                consumed[1] = dy;
            }
            K(false);
            if (consumed[0] == 0 && consumed[1] == 0) {
                return;
            }
            this.i2 = true;
        }
    }

    @Override // defpackage.aua
    public void onNestedScroll(@kya View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
    }

    @Override // defpackage.aua
    public void onNestedScrollAccepted(@kya View child, @kya View target, int axes, int type) {
        this.l2 = getNanoTime();
        this.m2 = 0.0f;
        this.j2 = 0.0f;
        this.k2 = 0.0f;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null) {
            bVar.setRtl(e());
        }
    }

    @Override // defpackage.aua
    public boolean onStartNestedScroll(@kya View child, @kya View target, int axes, int type) {
        androidx.constraintlayout.motion.widget.b.C0119b c0119b;
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        return (bVar == null || (c0119b = bVar.c) == null || c0119b.getTouchResponse() == null || (this.A1.c.getTouchResponse().getFlags() & 2) != 0) ? false : true;
    }

    @Override // defpackage.aua
    public void onStopNestedScroll(@kya View target, int type) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null) {
            float f2 = this.m2;
            if (f2 == 0.0f) {
                return;
            }
            bVar.A(this.j2 / f2, this.k2 / f2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null || !this.J1 || !bVar.F()) {
            return super.onTouchEvent(event);
        }
        androidx.constraintlayout.motion.widget.b.C0119b c0119b = this.A1.c;
        if (c0119b != null && !c0119b.isEnabled()) {
            return super.onTouchEvent(event);
        }
        this.A1.B(event, getCurrentState(), this);
        if (this.A1.c.isTransitionFlag(4)) {
            return this.A1.c.getTouchResponse().i();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.r2 == null) {
                this.r2 = new CopyOnWriteArrayList<>();
            }
            this.r2.add(motionHelper);
            if (motionHelper.isUsedOnShow()) {
                if (this.o2 == null) {
                    this.o2 = new ArrayList<>();
                }
                this.o2.add(motionHelper);
            }
            if (motionHelper.isUseOnHide()) {
                if (this.p2 == null) {
                    this.p2 = new ArrayList<>();
                }
                this.p2.add(motionHelper);
            }
            if (motionHelper.isDecorator()) {
                if (this.q2 == null) {
                    this.q2 = new ArrayList<>();
                }
                this.q2.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.o2;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.p2;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Deprecated
    public void rebuildMotion() {
        Log.e(j3, "This method is deprecated. Please call rebuildScene() instead.");
        rebuildScene();
    }

    public void rebuildScene() {
        this.V2.reEvaluateState();
        invalidate();
    }

    public boolean removeTransitionListener(l listener) {
        CopyOnWriteArrayList<l> copyOnWriteArrayList = this.r2;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        return copyOnWriteArrayList.remove(listener);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        androidx.constraintlayout.motion.widget.b bVar;
        androidx.constraintlayout.motion.widget.b.C0119b c0119b;
        if (!this.y2 && this.F1 == -1 && (bVar = this.A1) != null && (c0119b = bVar.c) != null) {
            int layoutDuringTransition = c0119b.getLayoutDuringTransition();
            if (layoutDuringTransition == 0) {
                return;
            }
            if (layoutDuringTransition == 2) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    this.K1.get(getChildAt(i2)).remeasure();
                }
                return;
            }
        }
        super.requestLayout();
    }

    @smd(api = 17)
    public void rotateTo(int id, int duration) {
        this.M2 = true;
        this.P2 = getWidth();
        this.Q2 = getHeight();
        int rotation = getDisplay().getRotation();
        this.N2 = (rotation + 1) % 4 <= (this.R2 + 1) % 4 ? 2 : 1;
        this.R2 = rotation;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            uih uihVar = this.O2.get(childAt);
            if (uihVar == null) {
                uihVar = new uih();
                this.O2.put(childAt, uihVar);
            }
            uihVar.getState(childAt);
        }
        this.E1 = -1;
        this.G1 = id;
        this.A1.D(-1, id);
        this.V2.c(this.c, null, this.A1.h(this.G1));
        this.N1 = 0.0f;
        this.O1 = 0.0f;
        invalidate();
        transitionToEnd(new b());
        if (duration > 0) {
            this.M1 = duration / 1000.0f;
        }
    }

    public void scheduleTransitionTo(int id) {
        if (getCurrentState() == -1) {
            transitionToState(id);
            return;
        }
        int[] iArr = this.K2;
        if (iArr == null) {
            this.K2 = new int[4];
        } else if (iArr.length <= this.L2) {
            this.K2 = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.K2;
        int i2 = this.L2;
        this.L2 = i2 + 1;
        iArr2[i2] = id;
    }

    public void setDebugMode(int debugMode) {
        this.X1 = debugMode;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean delayedApply) {
        this.T2 = delayedApply;
    }

    public void setInteractionEnabled(boolean enabled) {
        this.J1 = enabled;
    }

    public void setInterpolatedProgress(float pos) {
        if (this.A1 != null) {
            setState(m.MOVING);
            Interpolator interpolator = this.A1.getInterpolator();
            if (interpolator != null) {
                setProgress(interpolator.getInterpolation(pos));
                return;
            }
        }
        setProgress(pos);
    }

    public void setOnHide(float progress) {
        ArrayList<MotionHelper> arrayList = this.p2;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.p2.get(i2).setProgress(progress);
            }
        }
    }

    public void setOnShow(float progress) {
        ArrayList<MotionHelper> arrayList = this.o2;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.o2.get(i2).setProgress(progress);
            }
        }
    }

    public void setProgress(float pos, float velocity) {
        if (!isAttachedToWindow()) {
            if (this.I2 == null) {
                this.I2 = new k();
            }
            this.I2.setProgress(pos);
            this.I2.setVelocity(velocity);
            return;
        }
        setProgress(pos);
        setState(m.MOVING);
        this.D1 = velocity;
        if (velocity != 0.0f) {
            H(velocity > 0.0f ? 1.0f : 0.0f);
        } else {
            if (pos == 0.0f || pos == 1.0f) {
                return;
            }
            H(pos > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void setScene(androidx.constraintlayout.motion.widget.b scene) {
        this.A1 = scene;
        scene.setRtl(e());
        rebuildScene();
    }

    public void setStartState(int beginId) {
        if (isAttachedToWindow()) {
            this.F1 = beginId;
            return;
        }
        if (this.I2 == null) {
            this.I2 = new k();
        }
        this.I2.setStartState(beginId);
        this.I2.setEndState(beginId);
    }

    public void setState(m newState) {
        m mVar = m.FINISHED;
        if (newState == mVar && this.F1 == -1) {
            return;
        }
        m mVar2 = this.U2;
        this.U2 = newState;
        m mVar3 = m.MOVING;
        if (mVar2 == mVar3 && newState == mVar3) {
            fireTransitionChange();
        }
        int i2 = e.a[mVar2.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3 && newState == mVar) {
                L();
                return;
            }
            return;
        }
        if (newState == mVar3) {
            fireTransitionChange();
        }
        if (newState == mVar) {
            L();
        }
    }

    public void setTransition(int beginId, int endId) {
        if (!isAttachedToWindow()) {
            if (this.I2 == null) {
                this.I2 = new k();
            }
            this.I2.setStartState(beginId);
            this.I2.setEndState(endId);
            return;
        }
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null) {
            this.E1 = beginId;
            this.G1 = endId;
            bVar.D(beginId, endId);
            this.V2.c(this.c, this.A1.h(beginId), this.A1.h(endId));
            rebuildScene();
            this.O1 = 0.0f;
            transitionToStart();
        }
    }

    public void setTransitionDuration(int milliseconds) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar == null) {
            Log.e(j3, "MotionScene not defined");
        } else {
            bVar.setDuration(milliseconds);
        }
    }

    public void setTransitionListener(l listener) {
        this.U1 = listener;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.I2 == null) {
            this.I2 = new k();
        }
        this.I2.setTransitionState(bundle);
        if (isAttachedToWindow()) {
            this.I2.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return li3.getName(context, this.E1) + "->" + li3.getName(context, this.G1) + " (pos:" + this.O1 + " Dpos/Dt:" + this.D1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    public void touchAnimateTo(int touchUpMode, float position, float currentVelocity) {
        if (this.A1 == null || this.O1 == position) {
            return;
        }
        this.Z1 = true;
        this.L1 = getNanoTime();
        this.M1 = this.A1.getDuration() / 1000.0f;
        this.Q1 = position;
        this.S1 = true;
        if (touchUpMode == 0 || touchUpMode == 1 || touchUpMode == 2) {
            if (touchUpMode != 1 || touchUpMode == 7) {
                position = 0.0f;
            } else if (touchUpMode == 2 || touchUpMode == 6) {
                position = 1.0f;
            }
            if (this.A1.g() == 0) {
                this.a2.config(this.O1, position, currentVelocity, this.M1, this.A1.m(), this.A1.n());
            } else {
                this.a2.springConfig(this.O1, position, currentVelocity, this.A1.s(), this.A1.t(), this.A1.r(), this.A1.u(), this.A1.q());
            }
            int i2 = this.F1;
            this.Q1 = position;
            this.F1 = i2;
            this.B1 = this.a2;
        } else if (touchUpMode == 4) {
            this.b2.config(currentVelocity, this.O1, this.A1.m());
            this.B1 = this.b2;
        } else if (touchUpMode != 5) {
            if (touchUpMode == 6 || touchUpMode == 7) {
                if (touchUpMode != 1) {
                    position = 0.0f;
                } else {
                    position = 0.0f;
                }
                if (this.A1.g() == 0) {
                    this.a2.config(this.O1, position, currentVelocity, this.M1, this.A1.m(), this.A1.n());
                } else {
                    this.a2.springConfig(this.O1, position, currentVelocity, this.A1.s(), this.A1.t(), this.A1.r(), this.A1.u(), this.A1.q());
                }
                int i4 = this.F1;
                this.Q1 = position;
                this.F1 = i4;
                this.B1 = this.a2;
            }
        } else if (willJump(currentVelocity, this.O1, this.A1.m())) {
            this.b2.config(currentVelocity, this.O1, this.A1.m());
            this.B1 = this.b2;
        } else {
            this.a2.config(this.O1, position, currentVelocity, this.M1, this.A1.m(), this.A1.n());
            this.D1 = 0.0f;
            int i5 = this.F1;
            this.Q1 = position;
            this.F1 = i5;
            this.B1 = this.a2;
        }
        this.R1 = false;
        this.L1 = getNanoTime();
        invalidate();
    }

    public void touchSpringTo(float position, float currentVelocity) {
        if (this.A1 == null || this.O1 == position) {
            return;
        }
        this.Z1 = true;
        this.L1 = getNanoTime();
        this.M1 = this.A1.getDuration() / 1000.0f;
        this.Q1 = position;
        this.S1 = true;
        this.a2.springConfig(this.O1, position, currentVelocity, this.A1.s(), this.A1.t(), this.A1.r(), this.A1.u(), this.A1.q());
        int i2 = this.F1;
        this.Q1 = position;
        this.F1 = i2;
        this.B1 = this.a2;
        this.R1 = false;
        this.L1 = getNanoTime();
        invalidate();
    }

    public void transitionToEnd() {
        H(1.0f);
        this.J2 = null;
    }

    public void transitionToStart() {
        H(0.0f);
    }

    public void transitionToState(int id) {
        if (isAttachedToWindow()) {
            transitionToState(id, -1, -1);
            return;
        }
        if (this.I2 == null) {
            this.I2 = new k();
        }
        this.I2.setEndState(id);
    }

    public void updateState(int stateId, androidx.constraintlayout.widget.d set) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null) {
            bVar.setConstraintSet(stateId, set);
        }
        updateState();
        if (this.F1 == stateId) {
            set.applyTo(this);
        }
    }

    public void updateStateAnimate(int stateId, androidx.constraintlayout.widget.d set, int duration) {
        if (this.A1 != null && this.F1 == stateId) {
            updateState(R.id.view_transition, getConstraintSet(stateId));
            setState(R.id.view_transition, -1, -1);
            updateState(stateId, set);
            androidx.constraintlayout.motion.widget.b.C0119b c0119b = new androidx.constraintlayout.motion.widget.b.C0119b(-1, this.A1, R.id.view_transition, stateId);
            c0119b.setDuration(duration);
            setTransition(c0119b);
            transitionToEnd();
        }
    }

    public void viewTransition(int viewTransitionId, View... view) {
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null) {
            bVar.viewTransition(viewTransitionId, view);
        } else {
            Log.e(j3, " no motionScene");
        }
    }

    public static class j implements i {
        public static j b = new j();
        public VelocityTracker a;

        private j() {
        }

        public static j obtain() {
            b.a = VelocityTracker.obtain();
            return b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void addMovement(MotionEvent event) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(event);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void clear() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void computeCurrentVelocity(int units) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(units);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public float getXVelocity() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public float getYVelocity() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void recycle() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void computeCurrentVelocity(int units, float maxVelocity) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(units, maxVelocity);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public float getXVelocity(int id) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity(id);
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public float getYVelocity(int id) {
            if (this.a != null) {
                return getYVelocity(id);
            }
            return 0.0f;
        }
    }

    @Override // defpackage.bua
    public void onNestedScroll(@kya View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, int[] consumed) {
        if (this.i2 || dxConsumed != 0 || dyConsumed != 0) {
            consumed[0] = consumed[0] + dxUnconsumed;
            consumed[1] = consumed[1] + dyUnconsumed;
        }
        this.i2 = false;
    }

    public void transitionToEnd(Runnable onComplete) {
        H(1.0f);
        this.J2 = onComplete;
    }

    public void transitionToState(int id, int duration) {
        if (!isAttachedToWindow()) {
            if (this.I2 == null) {
                this.I2 = new k();
            }
            this.I2.setEndState(id);
            return;
        }
        transitionToState(id, -1, -1, duration);
    }

    public void updateState() {
        this.V2.c(this.c, this.A1.h(this.E1), this.A1.h(this.G1));
        rebuildScene();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int id, int screenWidth, int screenHeight) {
        setState(m.SETUP);
        this.F1 = id;
        this.E1 = -1;
        this.G1 = -1;
        androidx.constraintlayout.widget.b bVar = this.L;
        if (bVar != null) {
            bVar.updateConstraints(id, screenWidth, screenHeight);
            return;
        }
        androidx.constraintlayout.motion.widget.b bVar2 = this.A1;
        if (bVar2 != null) {
            bVar2.h(id).applyTo(this);
        }
    }

    public void setProgress(float pos) {
        if (pos < 0.0f || pos > 1.0f) {
            Log.w(j3, "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.I2 == null) {
                this.I2 = new k();
            }
            this.I2.setProgress(pos);
            return;
        }
        if (pos <= 0.0f) {
            if (this.O1 == 1.0f && this.F1 == this.G1) {
                setState(m.MOVING);
            }
            this.F1 = this.E1;
            if (this.O1 == 0.0f) {
                setState(m.FINISHED);
            }
        } else if (pos >= 1.0f) {
            if (this.O1 == 0.0f && this.F1 == this.E1) {
                setState(m.MOVING);
            }
            this.F1 = this.G1;
            if (this.O1 == 1.0f) {
                setState(m.FINISHED);
            }
        } else {
            this.F1 = -1;
            setState(m.MOVING);
        }
        if (this.A1 == null) {
            return;
        }
        this.R1 = true;
        this.Q1 = pos;
        this.N1 = pos;
        this.P1 = -1L;
        this.L1 = -1L;
        this.B1 = null;
        this.S1 = true;
        invalidate();
    }

    public void transitionToState(int id, int screenWidth, int screenHeight) {
        transitionToState(id, screenWidth, screenHeight, -1);
    }

    public void transitionToState(int id, int screenWidth, int screenHeight, int duration) {
        androidx.constraintlayout.widget.f fVar;
        int iConvertToConstraintSet;
        androidx.constraintlayout.motion.widget.b bVar = this.A1;
        if (bVar != null && (fVar = bVar.b) != null && (iConvertToConstraintSet = fVar.convertToConstraintSet(this.F1, id, screenWidth, screenHeight)) != -1) {
            id = iConvertToConstraintSet;
        }
        int i2 = this.F1;
        if (i2 == id) {
            return;
        }
        if (this.E1 == id) {
            H(0.0f);
            if (duration > 0) {
                this.M1 = duration / 1000.0f;
                return;
            }
            return;
        }
        if (this.G1 == id) {
            H(1.0f);
            if (duration > 0) {
                this.M1 = duration / 1000.0f;
                return;
            }
            return;
        }
        this.G1 = id;
        if (i2 != -1) {
            setTransition(i2, id);
            H(1.0f);
            this.O1 = 0.0f;
            transitionToEnd();
            if (duration > 0) {
                this.M1 = duration / 1000.0f;
                return;
            }
            return;
        }
        this.Z1 = false;
        this.Q1 = 1.0f;
        this.N1 = 0.0f;
        this.O1 = 0.0f;
        this.P1 = getNanoTime();
        this.L1 = getNanoTime();
        this.R1 = false;
        this.B1 = null;
        if (duration == -1) {
            this.M1 = this.A1.getDuration() / 1000.0f;
        }
        this.E1 = -1;
        this.A1.D(-1, this.G1);
        SparseArray sparseArray = new SparseArray();
        if (duration == 0) {
            this.M1 = this.A1.getDuration() / 1000.0f;
        } else if (duration > 0) {
            this.M1 = duration / 1000.0f;
        }
        int childCount = getChildCount();
        this.K1.clear();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            this.K1.put(childAt, new zia(childAt));
            sparseArray.put(childAt.getId(), this.K1.get(childAt));
        }
        this.S1 = true;
        this.V2.c(this.c, null, this.A1.h(id));
        rebuildScene();
        this.V2.build();
        computeCurrentPositions();
        int width = getWidth();
        int height = getHeight();
        if (this.q2 != null) {
            for (int i5 = 0; i5 < childCount; i5++) {
                zia ziaVar = this.K1.get(getChildAt(i5));
                if (ziaVar != null) {
                    this.A1.getKeyFrames(ziaVar);
                }
            }
            Iterator<MotionHelper> it = this.q2.iterator();
            while (it.hasNext()) {
                it.next().onPreSetup(this, this.K1);
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                zia ziaVar2 = this.K1.get(getChildAt(i6));
                if (ziaVar2 != null) {
                    ziaVar2.setup(width, height, this.M1, getNanoTime());
                }
            }
        } else {
            for (int i7 = 0; i7 < childCount; i7++) {
                zia ziaVar3 = this.K1.get(getChildAt(i7));
                if (ziaVar3 != null) {
                    this.A1.getKeyFrames(ziaVar3);
                    ziaVar3.setup(width, height, this.M1, getNanoTime());
                }
            }
        }
        float staggered = this.A1.getStaggered();
        if (staggered != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i8 = 0; i8 < childCount; i8++) {
                zia ziaVar4 = this.K1.get(getChildAt(i8));
                float finalY = ziaVar4.getFinalY() + ziaVar4.getFinalX();
                fMin = Math.min(fMin, finalY);
                fMax = Math.max(fMax, finalY);
            }
            for (int i9 = 0; i9 < childCount; i9++) {
                zia ziaVar5 = this.K1.get(getChildAt(i9));
                float finalX = ziaVar5.getFinalX();
                float finalY2 = ziaVar5.getFinalY();
                ziaVar5.o = 1.0f / (1.0f - staggered);
                ziaVar5.n = staggered - ((((finalX + finalY2) - fMin) * staggered) / (fMax - fMin));
            }
        }
        this.N1 = 0.0f;
        this.O1 = 0.0f;
        this.S1 = true;
        invalidate();
    }

    public void setTransition(int transitionId) {
        float f2;
        if (this.A1 != null) {
            androidx.constraintlayout.motion.widget.b.C0119b transition = getTransition(transitionId);
            this.E1 = transition.getStartConstraintSetId();
            this.G1 = transition.getEndConstraintSetId();
            if (!isAttachedToWindow()) {
                if (this.I2 == null) {
                    this.I2 = new k();
                }
                this.I2.setStartState(this.E1);
                this.I2.setEndState(this.G1);
                return;
            }
            int i2 = this.F1;
            if (i2 == this.E1) {
                f2 = 0.0f;
            } else {
                f2 = i2 == this.G1 ? 1.0f : Float.NaN;
            }
            this.A1.setTransition(transition);
            this.V2.c(this.c, this.A1.h(this.E1), this.A1.h(this.G1));
            rebuildScene();
            if (this.O1 != f2) {
                if (f2 == 0.0f) {
                    J(true);
                    this.A1.h(this.E1).applyTo(this);
                } else if (f2 == 1.0f) {
                    J(false);
                    this.A1.h(this.G1).applyTo(this);
                }
            }
            this.O1 = Float.isNaN(f2) ? 0.0f : f2;
            if (Float.isNaN(f2)) {
                StringBuilder sb = new StringBuilder();
                sb.append(li3.getLocation());
                sb.append(" transitionToStart ");
                transitionToStart();
                return;
            }
            setProgress(f2);
        }
    }

    private void checkStructure(int csetId, androidx.constraintlayout.widget.d set) {
        String name = li3.getName(getContext(), csetId);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            if (id == -1) {
                Log.w(j3, "CHECK: " + name + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (set.getConstraint(id) == null) {
                Log.w(j3, "CHECK: " + name + " NO CONSTRAINTS for " + li3.getName(childAt));
            }
        }
        int[] knownIds = set.getKnownIds();
        for (int i4 = 0; i4 < knownIds.length; i4++) {
            int i5 = knownIds[i4];
            String name2 = li3.getName(getContext(), i5);
            if (findViewById(knownIds[i4]) == null) {
                Log.w(j3, "CHECK: " + name + " NO View matches id " + name2);
            }
            if (set.getHeight(i5) == -1) {
                Log.w(j3, "CHECK: " + name + wja.c + name2 + ") no LAYOUT_HEIGHT");
            }
            if (set.getWidth(i5) == -1) {
                Log.w(j3, "CHECK: " + name + wja.c + name2 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    public void setTransition(androidx.constraintlayout.motion.widget.b.C0119b transition) {
        this.A1.setTransition(transition);
        setState(m.SETUP);
        if (this.F1 == this.A1.j()) {
            this.O1 = 1.0f;
            this.N1 = 1.0f;
            this.Q1 = 1.0f;
        } else {
            this.O1 = 0.0f;
            this.N1 = 0.0f;
            this.Q1 = 0.0f;
        }
        this.P1 = transition.isTransitionFlag(1) ? -1L : getNanoTime();
        int iV = this.A1.v();
        int iJ = this.A1.j();
        if (iV == this.E1 && iJ == this.G1) {
            return;
        }
        this.E1 = iV;
        this.G1 = iJ;
        this.A1.D(iV, iJ);
        this.V2.c(this.c, this.A1.h(this.E1), this.A1.h(this.G1));
        this.V2.setMeasuredId(this.E1, this.G1);
        this.V2.reEvaluateState();
        rebuildScene();
    }

    private void checkStructure(androidx.constraintlayout.motion.widget.b.C0119b transition) {
        if (transition.getStartConstraintSetId() == transition.getEndConstraintSetId()) {
            Log.e(j3, "CHECK: start and end constraint set should not be the same!");
        }
    }

    public MotionLayout(@kya Context context, @l1b AttributeSet attrs) {
        super(context, attrs);
        this.C1 = null;
        this.D1 = 0.0f;
        this.E1 = -1;
        this.F1 = -1;
        this.G1 = -1;
        this.H1 = 0;
        this.I1 = 0;
        this.J1 = true;
        this.K1 = new HashMap<>();
        this.L1 = 0L;
        this.M1 = 1.0f;
        this.N1 = 0.0f;
        this.O1 = 0.0f;
        this.Q1 = 0.0f;
        this.S1 = false;
        this.T1 = false;
        this.X1 = 0;
        this.Z1 = false;
        this.a2 = new rhf();
        this.b2 = new f();
        this.d2 = true;
        this.i2 = false;
        this.n2 = false;
        this.o2 = null;
        this.p2 = null;
        this.q2 = null;
        this.r2 = null;
        this.s2 = 0;
        this.t2 = -1L;
        this.u2 = 0.0f;
        this.v2 = 0;
        this.w2 = 0.0f;
        this.x2 = false;
        this.y2 = false;
        this.G2 = new od8();
        this.H2 = false;
        this.J2 = null;
        this.K2 = null;
        this.L2 = 0;
        this.M2 = false;
        this.N2 = 0;
        this.O2 = new HashMap<>();
        this.S2 = new Rect();
        this.T2 = false;
        this.U2 = m.UNDEFINED;
        this.V2 = new h();
        this.W2 = false;
        this.X2 = new RectF();
        this.Y2 = null;
        this.Z2 = null;
        this.a3 = new ArrayList<>();
        init(attrs);
    }

    public MotionLayout(@kya Context context, @l1b AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.C1 = null;
        this.D1 = 0.0f;
        this.E1 = -1;
        this.F1 = -1;
        this.G1 = -1;
        this.H1 = 0;
        this.I1 = 0;
        this.J1 = true;
        this.K1 = new HashMap<>();
        this.L1 = 0L;
        this.M1 = 1.0f;
        this.N1 = 0.0f;
        this.O1 = 0.0f;
        this.Q1 = 0.0f;
        this.S1 = false;
        this.T1 = false;
        this.X1 = 0;
        this.Z1 = false;
        this.a2 = new rhf();
        this.b2 = new f();
        this.d2 = true;
        this.i2 = false;
        this.n2 = false;
        this.o2 = null;
        this.p2 = null;
        this.q2 = null;
        this.r2 = null;
        this.s2 = 0;
        this.t2 = -1L;
        this.u2 = 0.0f;
        this.v2 = 0;
        this.w2 = 0.0f;
        this.x2 = false;
        this.y2 = false;
        this.G2 = new od8();
        this.H2 = false;
        this.J2 = null;
        this.K2 = null;
        this.L2 = 0;
        this.M2 = false;
        this.N2 = 0;
        this.O2 = new HashMap<>();
        this.S2 = new Rect();
        this.T2 = false;
        this.U2 = m.UNDEFINED;
        this.V2 = new h();
        this.W2 = false;
        this.X2 = new RectF();
        this.Y2 = null;
        this.Z2 = null;
        this.a3 = new ArrayList<>();
        init(attrs);
    }
}
