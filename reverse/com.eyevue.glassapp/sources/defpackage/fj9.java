package defpackage;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.ArcMotion;
import android.transition.PathMotion;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public final class fj9 extends Transition {
    public static final String A1 = "materialContainerTransition:shapeAppearance";
    public static final g D1;
    public static final g F1;
    public static final float G1 = -1.0f;
    public static final int o1 = 0;
    public static final int p1 = 1;
    public static final int q1 = 2;
    public static final int r1 = 0;
    public static final int s1 = 1;
    public static final int t1 = 2;
    public static final int u1 = 3;
    public static final int v1 = 0;
    public static final int w1 = 1;
    public static final int x1 = 2;
    public static final String y1 = "fj9";
    public static final String z1 = "materialContainerTransition:bounds";

    @m92
    public int C;

    @m92
    public int F;

    @m92
    public int H;

    @m92
    public int L;
    public int M;
    public int N;
    public int Q;

    @l1b
    public View X;

    @l1b
    public View Y;

    @l1b
    public mpe Z;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    @me7
    public int e;

    @me7
    public int f;

    @l1b
    public mpe g1;

    @l1b
    public f h1;

    @l1b
    public f i1;

    @l1b
    public f j1;

    @l1b
    public f k1;
    public boolean l1;

    @me7
    public int m;
    public float m1;
    public float n1;
    public static final String[] B1 = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};
    public static final g C1 = new g(new f(0.0f, 0.25f), new f(0.0f, 1.0f), new f(0.0f, 1.0f), new f(0.0f, 0.75f), null);
    public static final g E1 = new g(new f(0.1f, 0.4f), new f(0.1f, 1.0f), new f(0.1f, 1.0f), new f(0.1f, 0.9f), null);

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.a.setProgress(valueAnimator.getAnimatedFraction());
        }
    }

    public class b extends rog {
        public final /* synthetic */ View a;
        public final /* synthetic */ c b;
        public final /* synthetic */ View c;
        public final /* synthetic */ View d;

        public b(View view, c cVar, View view2, View view3) {
            this.a = view;
            this.b = cVar;
            this.c = view2;
            this.d = view3;
        }

        @Override // defpackage.rog, android.transition.Transition.TransitionListener
        public void onTransitionEnd(@kya Transition transition) {
            fj9.this.removeListener(this);
            if (fj9.this.b) {
                return;
            }
            this.c.setAlpha(1.0f);
            this.d.setAlpha(1.0f);
            jjh.getOverlay(this.a).remove(this.b);
        }

        @Override // defpackage.rog, android.transition.Transition.TransitionListener
        public void onTransitionStart(@kya Transition transition) {
            jjh.getOverlay(this.a).add(this.b);
            this.c.setAlpha(0.0f);
            this.d.setAlpha(0.0f);
        }
    }

    public static final class c extends Drawable {
        public static final int M = 754974720;
        public static final int N = -7829368;
        public static final float O = 0.3f;
        public static final float P = 1.5f;
        public final g A;
        public final od5 B;
        public final mq5 C;
        public final boolean D;
        public final Paint E;
        public final Path F;
        public sd5 G;
        public qq5 H;
        public RectF I;
        public float J;
        public float K;
        public float L;
        public final View a;
        public final RectF b;
        public final mpe c;
        public final float d;
        public final View e;
        public final RectF f;
        public final mpe g;
        public final float h;
        public final Paint i;
        public final Paint j;
        public final Paint k;
        public final Paint l;
        public final Paint m;
        public final yh9 n;
        public final PathMeasure o;
        public final float p;
        public final float[] q;
        public final boolean r;
        public final float s;
        public final float t;
        public final boolean u;
        public final rp9 v;
        public final RectF w;
        public final RectF x;
        public final RectF y;
        public final RectF z;

        public class a implements dp1.a {
            public a() {
            }

            @Override // dp1.a
            public void run(Canvas canvas) {
                c.this.a.draw(canvas);
            }
        }

        public class b implements dp1.a {
            public b() {
            }

            @Override // dp1.a
            public void run(Canvas canvas) {
                c.this.e.draw(canvas);
            }
        }

        public /* synthetic */ c(PathMotion pathMotion, View view, RectF rectF, mpe mpeVar, float f, View view2, RectF rectF2, mpe mpeVar2, float f2, int i, int i2, int i3, int i4, boolean z, boolean z2, od5 od5Var, mq5 mq5Var, g gVar, boolean z3, a aVar) {
            this(pathMotion, view, rectF, mpeVar, f, view2, rectF2, mpeVar2, f2, i, i2, i3, i4, z, z2, od5Var, mq5Var, gVar, z3);
        }

        private static float calculateElevationDxMultiplier(RectF rectF, float f) {
            return ((rectF.centerX() / (f / 2.0f)) - 1.0f) * 0.3f;
        }

        private static float calculateElevationDyMultiplier(RectF rectF, float f) {
            return (rectF.centerY() / f) * 1.5f;
        }

        private void drawDebugCumulativePath(Canvas canvas, RectF rectF, Path path, @m92 int i) {
            PointF motionPathPoint = getMotionPathPoint(rectF);
            if (this.L == 0.0f) {
                path.reset();
                path.moveTo(motionPathPoint.x, motionPathPoint.y);
            } else {
                path.lineTo(motionPathPoint.x, motionPathPoint.y);
                this.E.setColor(i);
                canvas.drawPath(path, this.E);
            }
        }

        private void drawDebugRect(Canvas canvas, RectF rectF, @m92 int i) {
            this.E.setColor(i);
            canvas.drawRect(rectF, this.E);
        }

        private void drawElevationShadow(Canvas canvas) {
            canvas.save();
            canvas.clipPath(this.n.d(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                drawElevationShadowWithPaintShadowLayer(canvas);
            } else {
                drawElevationShadowWithMaterialShapeDrawable(canvas);
            }
            canvas.restore();
        }

        private void drawElevationShadowWithMaterialShapeDrawable(Canvas canvas) {
            rp9 rp9Var = this.v;
            RectF rectF = this.I;
            rp9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.v.setElevation(this.J);
            this.v.setShadowVerticalOffset((int) this.K);
            this.v.setShapeAppearanceModel(this.n.c());
            this.v.draw(canvas);
        }

        private void drawElevationShadowWithPaintShadowLayer(Canvas canvas) {
            mpe mpeVarC = this.n.c();
            if (!mpeVarC.isRoundRect(this.I)) {
                canvas.drawPath(this.n.d(), this.l);
            } else {
                float cornerSize = mpeVarC.getTopLeftCornerSize().getCornerSize(this.I);
                canvas.drawRoundRect(this.I, cornerSize, cornerSize, this.l);
            }
        }

        private void drawEndView(Canvas canvas) {
            maybeDrawContainerColor(canvas, this.k);
            Rect bounds = getBounds();
            RectF rectF = this.y;
            zog.v(canvas, bounds, rectF.left, rectF.top, this.H.b, this.G.b, new b());
        }

        private void drawStartView(Canvas canvas) {
            maybeDrawContainerColor(canvas, this.j);
            Rect bounds = getBounds();
            RectF rectF = this.w;
            zog.v(canvas, bounds, rectF.left, rectF.top, this.H.a, this.G.a, new a());
        }

        private static PointF getMotionPathPoint(RectF rectF) {
            return new PointF(rectF.centerX(), rectF.top);
        }

        private void maybeDrawContainerColor(Canvas canvas, Paint paint) {
            if (paint.getColor() == 0 || paint.getAlpha() <= 0) {
                return;
            }
            canvas.drawRect(getBounds(), paint);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProgress(float f) {
            if (this.L != f) {
                updateProgress(f);
            }
        }

        private void updateProgress(float f) {
            float f2;
            float f3;
            this.L = f;
            this.m.setAlpha((int) (this.r ? zog.k(0.0f, 255.0f, f) : zog.k(255.0f, 0.0f, f)));
            this.o.getPosTan(this.p * f, this.q, null);
            float[] fArr = this.q;
            float f4 = fArr[0];
            float f5 = fArr[1];
            if (f > 1.0f || f < 0.0f) {
                if (f > 1.0f) {
                    f3 = (f - 1.0f) / 0.00999999f;
                    f2 = 0.99f;
                } else {
                    f2 = 0.01f;
                    f3 = (f / 0.01f) * (-1.0f);
                }
                this.o.getPosTan(this.p * f2, fArr, null);
                float[] fArr2 = this.q;
                f4 += (f4 - fArr2[0]) * f3;
                f5 += (f5 - fArr2[1]) * f3;
            }
            float f6 = f4;
            float f7 = f5;
            qq5 qq5VarEvaluate = this.C.evaluate(f, ((Float) fqc.checkNotNull(Float.valueOf(this.A.b.a))).floatValue(), ((Float) fqc.checkNotNull(Float.valueOf(this.A.b.b))).floatValue(), this.b.width(), this.b.height(), this.f.width(), this.f.height());
            this.H = qq5VarEvaluate;
            RectF rectF = this.w;
            float f8 = qq5VarEvaluate.c;
            rectF.set(f6 - (f8 / 2.0f), f7, (f8 / 2.0f) + f6, qq5VarEvaluate.d + f7);
            RectF rectF2 = this.y;
            qq5 qq5Var = this.H;
            float f9 = qq5Var.e;
            rectF2.set(f6 - (f9 / 2.0f), f7, f6 + (f9 / 2.0f), qq5Var.f + f7);
            this.x.set(this.w);
            this.z.set(this.y);
            float fFloatValue = ((Float) fqc.checkNotNull(Float.valueOf(this.A.c.a))).floatValue();
            float fFloatValue2 = ((Float) fqc.checkNotNull(Float.valueOf(this.A.c.b))).floatValue();
            boolean zShouldMaskStartBounds = this.C.shouldMaskStartBounds(this.H);
            RectF rectF3 = zShouldMaskStartBounds ? this.x : this.z;
            float fL = zog.l(0.0f, 1.0f, fFloatValue, fFloatValue2, f);
            if (!zShouldMaskStartBounds) {
                fL = 1.0f - fL;
            }
            this.C.applyMask(rectF3, fL, this.H);
            this.I = new RectF(Math.min(this.x.left, this.z.left), Math.min(this.x.top, this.z.top), Math.max(this.x.right, this.z.right), Math.max(this.x.bottom, this.z.bottom));
            this.n.b(f, this.c, this.g, this.w, this.x, this.z, this.A.d);
            this.J = zog.k(this.d, this.h, f);
            float fCalculateElevationDxMultiplier = calculateElevationDxMultiplier(this.I, this.s);
            float fCalculateElevationDyMultiplier = calculateElevationDyMultiplier(this.I, this.t);
            float f10 = this.J;
            float f11 = (int) (fCalculateElevationDyMultiplier * f10);
            this.K = f11;
            this.l.setShadowLayer(f10, (int) (fCalculateElevationDxMultiplier * f10), f11, 754974720);
            this.G = this.B.evaluate(f, ((Float) fqc.checkNotNull(Float.valueOf(this.A.a.a))).floatValue(), ((Float) fqc.checkNotNull(Float.valueOf(this.A.a.b))).floatValue(), 0.35f);
            if (this.j.getColor() != 0) {
                this.j.setAlpha(this.G.a);
            }
            if (this.k.getColor() != 0) {
                this.k.setAlpha(this.G.b);
            }
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@kya Canvas canvas) {
            if (this.m.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.m);
            }
            int iSave = this.D ? canvas.save() : -1;
            if (this.u && this.J > 0.0f) {
                drawElevationShadow(canvas);
            }
            this.n.a(canvas);
            maybeDrawContainerColor(canvas, this.i);
            if (this.G.c) {
                drawStartView(canvas);
                drawEndView(canvas);
            } else {
                drawEndView(canvas);
                drawStartView(canvas);
            }
            if (this.D) {
                canvas.restoreToCount(iSave);
                drawDebugCumulativePath(canvas, this.w, this.F, -65281);
                drawDebugRect(canvas, this.x, -256);
                drawDebugRect(canvas, this.w, -16711936);
                drawDebugRect(canvas, this.z, -16711681);
                drawDebugRect(canvas, this.y, -16776961);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            throw new UnsupportedOperationException("Setting alpha on is not supported");
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@l1b ColorFilter colorFilter) {
            throw new UnsupportedOperationException("Setting a color filter is not supported");
        }

        private c(PathMotion pathMotion, View view, RectF rectF, mpe mpeVar, float f, View view2, RectF rectF2, mpe mpeVar2, float f2, @m92 int i, @m92 int i2, @m92 int i3, int i4, boolean z, boolean z2, od5 od5Var, mq5 mq5Var, g gVar, boolean z3) {
            Paint paint = new Paint();
            this.i = paint;
            Paint paint2 = new Paint();
            this.j = paint2;
            Paint paint3 = new Paint();
            this.k = paint3;
            this.l = new Paint();
            Paint paint4 = new Paint();
            this.m = paint4;
            this.n = new yh9();
            this.q = new float[]{rectF.centerX(), rectF.top};
            rp9 rp9Var = new rp9();
            this.v = rp9Var;
            Paint paint5 = new Paint();
            this.E = paint5;
            this.F = new Path();
            this.a = view;
            this.b = rectF;
            this.c = mpeVar;
            this.d = f;
            this.e = view2;
            this.f = rectF2;
            this.g = mpeVar2;
            this.h = f2;
            this.r = z;
            this.u = z2;
            this.B = od5Var;
            this.C = mq5Var;
            this.A = gVar;
            this.D = z3;
            WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            this.s = displayMetrics.widthPixels;
            this.t = displayMetrics.heightPixels;
            paint.setColor(i);
            paint2.setColor(i2);
            paint3.setColor(i3);
            rp9Var.setFillColor(ColorStateList.valueOf(0));
            rp9Var.setShadowCompatibilityMode(2);
            rp9Var.setShadowBitmapDrawingEnable(false);
            rp9Var.setShadowColor(-7829368);
            RectF rectF3 = new RectF(rectF);
            this.w = rectF3;
            this.x = new RectF(rectF3);
            RectF rectF4 = new RectF(rectF3);
            this.y = rectF4;
            this.z = new RectF(rectF4);
            PointF motionPathPoint = getMotionPathPoint(rectF);
            PointF motionPathPoint2 = getMotionPathPoint(rectF2);
            PathMeasure pathMeasure = new PathMeasure(pathMotion.getPath(motionPathPoint.x, motionPathPoint.y, motionPathPoint2.x, motionPathPoint2.y), false);
            this.o = pathMeasure;
            this.p = pathMeasure.getLength();
            paint4.setStyle(Paint.Style.FILL);
            paint4.setShader(zog.d(i4));
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeWidth(10.0f);
            updateProgress(0.0f);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public static class f {

        @it5(from = 0.0d, to = 1.0d)
        public final float a;

        @it5(from = 0.0d, to = 1.0d)
        public final float b;

        public f(@it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2) {
            this.a = f;
            this.b = f2;
        }

        @it5(from = 0.0d, to = 1.0d)
        public float getEnd() {
            return this.b;
        }

        @it5(from = 0.0d, to = 1.0d)
        public float getStart() {
            return this.a;
        }
    }

    public static class g {

        @kya
        public final f a;

        @kya
        public final f b;

        @kya
        public final f c;

        @kya
        public final f d;

        public /* synthetic */ g(f fVar, f fVar2, f fVar3, f fVar4, a aVar) {
            this(fVar, fVar2, fVar3, fVar4);
        }

        private g(@kya f fVar, @kya f fVar2, @kya f fVar3, @kya f fVar4) {
            this.a = fVar;
            this.b = fVar2;
            this.c = fVar3;
            this.d = fVar4;
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    static {
        a aVar = null;
        D1 = new g(new f(0.6f, 0.9f), new f(0.0f, 1.0f), new f(0.0f, 0.9f), new f(0.3f, 0.9f), aVar);
        F1 = new g(new f(0.6f, 0.9f), new f(0.0f, 0.9f), new f(0.0f, 0.9f), new f(0.2f, 0.9f), aVar);
    }

    public fj9() {
        this.a = false;
        this.b = false;
        this.c = false;
        this.d = false;
        this.e = R.id.content;
        this.f = -1;
        this.m = -1;
        this.C = 0;
        this.F = 0;
        this.H = 0;
        this.L = 1375731712;
        this.M = 0;
        this.N = 0;
        this.Q = 0;
        this.l1 = Build.VERSION.SDK_INT >= 28;
        this.m1 = -1.0f;
        this.n1 = -1.0f;
    }

    private g buildThresholdsGroup(boolean z) {
        PathMotion pathMotion = getPathMotion();
        return ((pathMotion instanceof ArcMotion) || (pathMotion instanceof vi9)) ? getThresholdsOrDefault(z, E1, F1) : getThresholdsOrDefault(z, C1, D1);
    }

    private static RectF calculateDrawableBounds(View view, @l1b View view2, float f2, float f3) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        RectF rectFH = zog.h(view2);
        rectFH.offset(f2, f3);
        return rectFH;
    }

    private static mpe captureShapeAppearance(@kya View view, @kya RectF rectF, @l1b mpe mpeVar) {
        return zog.c(getShapeAppearance(view, mpeVar), rectF);
    }

    private static void captureValues(@kya TransitionValues transitionValues, @l1b View view, @me7 int i, @l1b mpe mpeVar) {
        if (i != -1) {
            transitionValues.view = zog.g(transitionValues.view, i);
        } else if (view != null) {
            transitionValues.view = view;
        } else if (transitionValues.view.getTag(com.google.android.material.R.id.mtrl_motion_snapshot_view) instanceof View) {
            View view2 = (View) transitionValues.view.getTag(com.google.android.material.R.id.mtrl_motion_snapshot_view);
            transitionValues.view.setTag(com.google.android.material.R.id.mtrl_motion_snapshot_view, null);
            transitionValues.view = view2;
        }
        View view3 = transitionValues.view;
        if (!vfh.isLaidOut(view3) && view3.getWidth() == 0 && view3.getHeight() == 0) {
            return;
        }
        RectF rectFI = view3.getParent() == null ? zog.i(view3) : zog.h(view3);
        transitionValues.values.put("materialContainerTransition:bounds", rectFI);
        transitionValues.values.put("materialContainerTransition:shapeAppearance", captureShapeAppearance(view3, rectFI, mpeVar));
    }

    private static float getElevationOrDefault(float f2, View view) {
        return f2 != -1.0f ? f2 : vfh.getElevation(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static mpe getShapeAppearance(@kya View view, @l1b mpe mpeVar) {
        if (mpeVar != null) {
            return mpeVar;
        }
        if (view.getTag(com.google.android.material.R.id.mtrl_motion_snapshot_view) instanceof mpe) {
            return (mpe) view.getTag(com.google.android.material.R.id.mtrl_motion_snapshot_view);
        }
        Context context = view.getContext();
        int transitionShapeAppearanceResId = getTransitionShapeAppearanceResId(context);
        if (transitionShapeAppearanceResId != -1) {
            return mpe.builder(context, transitionShapeAppearanceResId, 0).build();
        }
        return view instanceof hqe ? ((hqe) view).getShapeAppearanceModel() : mpe.builder().build();
    }

    private g getThresholdsOrDefault(boolean z, g gVar, g gVar2) {
        if (!z) {
            gVar = gVar2;
        }
        return new g((f) zog.e(this.h1, gVar.a), (f) zog.e(this.i1, gVar.b), (f) zog.e(this.j1, gVar.c), (f) zog.e(this.k1, gVar.d), null);
    }

    @qnf
    private static int getTransitionShapeAppearanceResId(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{com.google.android.material.R.attr.transitionShapeAppearance});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private boolean isEntering(@kya RectF rectF, @kya RectF rectF2) {
        int i = this.M;
        if (i == 0) {
            return zog.b(rectF2) > zog.b(rectF);
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.M);
    }

    private void maybeApplyThemeValues(Context context, boolean z) {
        zog.r(this, context, com.google.android.material.R.attr.motionEasingEmphasizedInterpolator, qy.b);
        zog.q(this, context, z ? com.google.android.material.R.attr.motionDurationLong2 : com.google.android.material.R.attr.motionDurationMedium4);
        if (this.c) {
            return;
        }
        zog.s(this, context, com.google.android.material.R.attr.motionPath);
    }

    @Override // android.transition.Transition
    public void captureEndValues(@kya TransitionValues transitionValues) {
        captureValues(transitionValues, this.Y, this.m, this.g1);
    }

    @Override // android.transition.Transition
    public void captureStartValues(@kya TransitionValues transitionValues) {
        captureValues(transitionValues, this.X, this.f, this.Z);
    }

    @Override // android.transition.Transition
    @l1b
    public Animator createAnimator(@kya ViewGroup viewGroup, @l1b TransitionValues transitionValues, @l1b TransitionValues transitionValues2) {
        View viewF;
        View view;
        if (transitionValues != null && transitionValues2 != null) {
            RectF rectF = (RectF) transitionValues.values.get("materialContainerTransition:bounds");
            mpe mpeVar = (mpe) transitionValues.values.get("materialContainerTransition:shapeAppearance");
            if (rectF != null && mpeVar != null) {
                RectF rectF2 = (RectF) transitionValues2.values.get("materialContainerTransition:bounds");
                mpe mpeVar2 = (mpe) transitionValues2.values.get("materialContainerTransition:shapeAppearance");
                if (rectF2 == null || mpeVar2 == null) {
                    Log.w(y1, "Skipping due to null end bounds. Ensure end view is laid out and measured.");
                    return null;
                }
                View view2 = transitionValues.view;
                View view3 = transitionValues2.view;
                View view4 = view3.getParent() != null ? view3 : view2;
                if (this.e == view4.getId()) {
                    viewF = (View) view4.getParent();
                    view = view4;
                } else {
                    viewF = zog.f(view4, this.e);
                    view = null;
                }
                RectF rectFH = zog.h(viewF);
                float f2 = -rectFH.left;
                float f3 = -rectFH.top;
                RectF rectFCalculateDrawableBounds = calculateDrawableBounds(viewF, view, f2, f3);
                rectF.offset(f2, f3);
                rectF2.offset(f2, f3);
                boolean zIsEntering = isEntering(rectF, rectF2);
                if (!this.d) {
                    maybeApplyThemeValues(view4.getContext(), zIsEntering);
                }
                c cVar = new c(getPathMotion(), view2, rectF, mpeVar, getElevationOrDefault(this.m1, view2), view3, rectF2, mpeVar2, getElevationOrDefault(this.n1, view3), this.C, this.F, this.H, this.L, zIsEntering, this.l1, rd5.a(this.N, zIsEntering), pq5.a(this.Q, zIsEntering, rectF, rectF2), buildThresholdsGroup(zIsEntering), this.a, null);
                cVar.setBounds(Math.round(rectFCalculateDrawableBounds.left), Math.round(rectFCalculateDrawableBounds.top), Math.round(rectFCalculateDrawableBounds.right), Math.round(rectFCalculateDrawableBounds.bottom));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new a(cVar));
                addListener(new b(viewF, cVar, view2, view3));
                return valueAnimatorOfFloat;
            }
            Log.w(y1, "Skipping due to null start bounds. Ensure start view is laid out and measured.");
        }
        return null;
    }

    @m92
    public int getContainerColor() {
        return this.C;
    }

    @me7
    public int getDrawingViewId() {
        return this.e;
    }

    @m92
    public int getEndContainerColor() {
        return this.H;
    }

    public float getEndElevation() {
        return this.n1;
    }

    @l1b
    public mpe getEndShapeAppearanceModel() {
        return this.g1;
    }

    @l1b
    public View getEndView() {
        return this.Y;
    }

    @me7
    public int getEndViewId() {
        return this.m;
    }

    public int getFadeMode() {
        return this.N;
    }

    @l1b
    public f getFadeProgressThresholds() {
        return this.h1;
    }

    public int getFitMode() {
        return this.Q;
    }

    @l1b
    public f getScaleMaskProgressThresholds() {
        return this.j1;
    }

    @l1b
    public f getScaleProgressThresholds() {
        return this.i1;
    }

    @m92
    public int getScrimColor() {
        return this.L;
    }

    @l1b
    public f getShapeMaskProgressThresholds() {
        return this.k1;
    }

    @m92
    public int getStartContainerColor() {
        return this.F;
    }

    public float getStartElevation() {
        return this.m1;
    }

    @l1b
    public mpe getStartShapeAppearanceModel() {
        return this.Z;
    }

    @l1b
    public View getStartView() {
        return this.X;
    }

    @me7
    public int getStartViewId() {
        return this.f;
    }

    public int getTransitionDirection() {
        return this.M;
    }

    @Override // android.transition.Transition
    @l1b
    public String[] getTransitionProperties() {
        return B1;
    }

    public boolean isDrawDebugEnabled() {
        return this.a;
    }

    public boolean isElevationShadowEnabled() {
        return this.l1;
    }

    public boolean isHoldAtEndEnabled() {
        return this.b;
    }

    public void setAllContainerColors(@m92 int i) {
        this.C = i;
        this.F = i;
        this.H = i;
    }

    public void setContainerColor(@m92 int i) {
        this.C = i;
    }

    public void setDrawDebugEnabled(boolean z) {
        this.a = z;
    }

    public void setDrawingViewId(@me7 int i) {
        this.e = i;
    }

    public void setElevationShadowEnabled(boolean z) {
        this.l1 = z;
    }

    public void setEndContainerColor(@m92 int i) {
        this.H = i;
    }

    public void setEndElevation(float f2) {
        this.n1 = f2;
    }

    public void setEndShapeAppearanceModel(@l1b mpe mpeVar) {
        this.g1 = mpeVar;
    }

    public void setEndView(@l1b View view) {
        this.Y = view;
    }

    public void setEndViewId(@me7 int i) {
        this.m = i;
    }

    public void setFadeMode(int i) {
        this.N = i;
    }

    public void setFadeProgressThresholds(@l1b f fVar) {
        this.h1 = fVar;
    }

    public void setFitMode(int i) {
        this.Q = i;
    }

    public void setHoldAtEndEnabled(boolean z) {
        this.b = z;
    }

    @Override // android.transition.Transition
    public void setPathMotion(@l1b PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.c = true;
    }

    public void setScaleMaskProgressThresholds(@l1b f fVar) {
        this.j1 = fVar;
    }

    public void setScaleProgressThresholds(@l1b f fVar) {
        this.i1 = fVar;
    }

    public void setScrimColor(@m92 int i) {
        this.L = i;
    }

    public void setShapeMaskProgressThresholds(@l1b f fVar) {
        this.k1 = fVar;
    }

    public void setStartContainerColor(@m92 int i) {
        this.F = i;
    }

    public void setStartElevation(float f2) {
        this.m1 = f2;
    }

    public void setStartShapeAppearanceModel(@l1b mpe mpeVar) {
        this.Z = mpeVar;
    }

    public void setStartView(@l1b View view) {
        this.X = view;
    }

    public void setStartViewId(@me7 int i) {
        this.f = i;
    }

    public void setTransitionDirection(int i) {
        this.M = i;
    }

    public fj9(@kya Context context, boolean z) {
        this.a = false;
        this.b = false;
        this.c = false;
        this.d = false;
        this.e = R.id.content;
        this.f = -1;
        this.m = -1;
        this.C = 0;
        this.F = 0;
        this.H = 0;
        this.L = 1375731712;
        this.M = 0;
        this.N = 0;
        this.Q = 0;
        this.l1 = Build.VERSION.SDK_INT >= 28;
        this.m1 = -1.0f;
        this.n1 = -1.0f;
        maybeApplyThemeValues(context, z);
        this.d = true;
    }
}
