package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.R;
import defpackage.dz;
import defpackage.fqc;
import defpackage.hqe;
import defpackage.iff;
import defpackage.kpe;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mi4;
import defpackage.mpe;
import defpackage.oq9;
import defpackage.q91;
import defpackage.qy;
import defpackage.ri7;
import defpackage.rp9;
import defpackage.sp9;
import defpackage.uja;
import defpackage.vfh;
import defpackage.wja;
import defpackage.yrd;
import defpackage.zrd;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final long E = 100;
    public static final long F = 100;
    public static final int G = 0;
    public static final int H = 1;
    public static final int I = 2;
    public static final float J = 1.5f;
    public static final float K = 0.0f;
    public static final float L = 0.4f;
    public static final float M = 0.4f;
    public static final float N = 1.0f;
    public static final float O = 1.0f;
    public static final float P = 1.0f;
    public static final float Q = 0.0f;
    public static final float R = 0.0f;

    @l1b
    public ViewTreeObserver.OnPreDrawListener C;

    @l1b
    public mpe a;

    @l1b
    public rp9 b;

    @l1b
    public Drawable c;

    @l1b
    public q91 d;

    @l1b
    public Drawable e;
    public boolean f;
    public float h;
    public float i;
    public float j;
    public int k;

    @kya
    public final iff l;

    @l1b
    public Animator m;

    @l1b
    public uja n;

    @l1b
    public uja o;
    public float p;
    public int r;
    public ArrayList<Animator.AnimatorListener> t;
    public ArrayList<Animator.AnimatorListener> u;
    public ArrayList<j> v;
    public final FloatingActionButton w;
    public final kpe x;
    public static final TimeInterpolator D = qy.c;
    public static final int S = R.attr.motionDurationLong2;
    public static final int T = R.attr.motionEasingEmphasizedInterpolator;
    public static final int U = R.attr.motionDurationMedium1;
    public static final int V = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] W = {16842919, 16842910};
    public static final int[] X = {android.R.attr.state_hovered, android.R.attr.state_focused, 16842910};
    public static final int[] Y = {android.R.attr.state_focused, 16842910};
    public static final int[] Z = {android.R.attr.state_hovered, 16842910};
    public static final int[] a0 = {16842910};
    public static final int[] b0 = new int[0];
    public boolean g = true;
    public float q = 1.0f;
    public int s = 0;
    public final Rect y = new Rect();
    public final RectF z = new RectF();
    public final RectF A = new RectF();
    public final Matrix B = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$a, reason: collision with other inner class name */
    public class C0251a extends AnimatorListenerAdapter {
        public boolean a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ k c;

        public C0251a(boolean z, k kVar) {
            this.b = z;
            this.c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.s = 0;
            a.this.m = null;
            if (this.a) {
                return;
            }
            FloatingActionButton floatingActionButton = a.this.w;
            boolean z = this.b;
            floatingActionButton.internalSetVisibility(z ? 8 : 4, z);
            k kVar = this.c;
            if (kVar != null) {
                kVar.onHidden();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.w.internalSetVisibility(0, this.b);
            a.this.s = 1;
            a.this.m = animator;
            this.a = false;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ k b;

        public b(boolean z, k kVar) {
            this.a = z;
            this.b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.s = 0;
            a.this.m = null;
            k kVar = this.b;
            if (kVar != null) {
                kVar.onShown();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.w.internalSetVisibility(0, this.a);
            a.this.s = 2;
            a.this.m = animator;
        }
    }

    public class c extends oq9 {
        public c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.oq9, android.animation.TypeEvaluator
        public Matrix evaluate(float f, @kya Matrix matrix, @kya Matrix matrix2) {
            a.this.q = f;
            return super.evaluate(f, matrix, matrix2);
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ Matrix C;
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;
        public final /* synthetic */ float f;
        public final /* synthetic */ float m;

        public d(float f, float f2, float f3, float f4, float f5, float f6, float f7, Matrix matrix) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f = f6;
            this.m = f7;
            this.C = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.w.setAlpha(qy.lerp(this.a, this.b, 0.0f, 0.2f, fFloatValue));
            a.this.w.setScaleX(qy.lerp(this.c, this.d, fFloatValue));
            a.this.w.setScaleY(qy.lerp(this.e, this.d, fFloatValue));
            a.this.q = qy.lerp(this.f, this.m, fFloatValue);
            a.this.calculateImageMatrixFromScale(qy.lerp(this.f, this.m, fFloatValue), this.C);
            a.this.w.setImageMatrix(this.C);
        }
    }

    public class e implements TypeEvaluator<Float> {
        public FloatEvaluator a = new FloatEvaluator();

        public e() {
        }

        @Override // android.animation.TypeEvaluator
        public Float evaluate(float f, Float f2, Float f3) {
            float fFloatValue = this.a.evaluate(f, (Number) f2, (Number) f3).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    public class f implements ViewTreeObserver.OnPreDrawListener {
        public f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a.this.A();
            return true;
        }
    }

    public class g extends m {
        public g() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        public float a() {
            return 0.0f;
        }
    }

    public class h extends m {
        public h() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        public float a() {
            a aVar = a.this;
            return aVar.h + aVar.i;
        }
    }

    public class i extends m {
        public i() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        public float a() {
            a aVar = a.this;
            return aVar.h + aVar.j;
        }
    }

    public interface j {
        void onScaleChanged();

        void onTranslationChanged();
    }

    public interface k {
        void onHidden();

        void onShown();
    }

    public class l extends m {
        public l() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        public float a() {
            return a.this.h;
        }
    }

    public abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public boolean a;
        public float b;
        public float c;

        private m() {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.a0((int) this.c);
            this.a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            if (!this.a) {
                rp9 rp9Var = a.this.b;
                this.b = rp9Var == null ? 0.0f : rp9Var.getElevation();
                this.c = a();
                this.a = true;
            }
            a aVar = a.this;
            float f = this.b;
            aVar.a0((int) (f + ((this.c - f) * valueAnimator.getAnimatedFraction())));
        }

        public /* synthetic */ m(a aVar, C0251a c0251a) {
            this();
        }
    }

    public a(FloatingActionButton floatingActionButton, kpe kpeVar) {
        this.w = floatingActionButton;
        this.x = kpeVar;
        iff iffVar = new iff();
        this.l = iffVar;
        iffVar.addState(W, createElevationAnimator(new i()));
        iffVar.addState(X, createElevationAnimator(new h()));
        iffVar.addState(Y, createElevationAnimator(new h()));
        iffVar.addState(Z, createElevationAnimator(new h()));
        iffVar.addState(a0, createElevationAnimator(new l()));
        iffVar.addState(b0, createElevationAnimator(new g()));
        this.p = floatingActionButton.getRotation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateImageMatrixFromScale(float f2, @kya Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.w.getDrawable();
        if (drawable == null || this.r == 0) {
            return;
        }
        RectF rectF = this.z;
        RectF rectF2 = this.A;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i2 = this.r;
        rectF2.set(0.0f, 0.0f, i2, i2);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i3 = this.r;
        matrix.postScale(f2, f2, i3 / 2.0f, i3 / 2.0f);
    }

    @kya
    private AnimatorSet createAnimator(@kya uja ujaVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.ALPHA, f2);
        ujaVar.getTiming("opacity").apply(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        ujaVar.getTiming("scale").apply(objectAnimatorOfFloat2);
        workAroundOreoBug(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        ujaVar.getTiming("scale").apply(objectAnimatorOfFloat3);
        workAroundOreoBug(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        calculateImageMatrixFromScale(f4, this.B);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.w, new ri7(), new c(), new Matrix(this.B));
        ujaVar.getTiming("iconScale").apply(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        dz.playTogether(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet createDefaultAnimator(float f2, float f3, float f4, int i2, int i3) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d(this.w.getAlpha(), f2, this.w.getScaleX(), f3, this.w.getScaleY(), this.q, f4, new Matrix(this.B)));
        arrayList.add(valueAnimatorOfFloat);
        dz.playTogether(animatorSet, arrayList);
        animatorSet.setDuration(wja.resolveThemeDuration(this.w.getContext(), i2, this.w.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(wja.resolveThemeInterpolator(this.w.getContext(), i3, qy.b));
        return animatorSet;
    }

    @kya
    private ValueAnimator createElevationAnimator(@kya m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    @kya
    private ViewTreeObserver.OnPreDrawListener getOrCreatePreDrawListener() {
        if (this.C == null) {
            this.C = new f();
        }
        return this.C;
    }

    private boolean shouldAnimateVisibilityChange() {
        return vfh.isLaidOut(this.w) && !this.w.isInEditMode();
    }

    private void workAroundOreoBug(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    public void A() {
        float rotation = this.w.getRotation();
        if (this.p != rotation) {
            this.p = rotation;
            X();
        }
    }

    public void B() {
        ArrayList<j> arrayList = this.v;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onScaleChanged();
            }
        }
    }

    public void C() {
        ArrayList<j> arrayList = this.v;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onTranslationChanged();
            }
        }
    }

    public void D(@kya Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.t;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    public void E(@kya j jVar) {
        ArrayList<j> arrayList = this.v;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(jVar);
    }

    public boolean F() {
        return true;
    }

    public void G(@l1b ColorStateList colorStateList) {
        rp9 rp9Var = this.b;
        if (rp9Var != null) {
            rp9Var.setTintList(colorStateList);
        }
        q91 q91Var = this.d;
        if (q91Var != null) {
            q91Var.b(colorStateList);
        }
    }

    public void H(@l1b PorterDuff.Mode mode) {
        rp9 rp9Var = this.b;
        if (rp9Var != null) {
            rp9Var.setTintMode(mode);
        }
    }

    public final void I(float f2) {
        if (this.h != f2) {
            this.h = f2;
            y(f2, this.i, this.j);
        }
    }

    public void J(boolean z) {
        this.f = z;
    }

    public final void K(@l1b uja ujaVar) {
        this.o = ujaVar;
    }

    public final void L(float f2) {
        if (this.i != f2) {
            this.i = f2;
            y(this.h, f2, this.j);
        }
    }

    public final void M(float f2) {
        this.q = f2;
        Matrix matrix = this.B;
        calculateImageMatrixFromScale(f2, matrix);
        this.w.setImageMatrix(matrix);
    }

    public final void N(int i2) {
        if (this.r != i2) {
            this.r = i2;
            Y();
        }
    }

    public void O(int i2) {
        this.k = i2;
    }

    public final void P(float f2) {
        if (this.j != f2) {
            this.j = f2;
            y(this.h, this.i, f2);
        }
    }

    public void Q(@l1b ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            mi4.setTintList(drawable, zrd.sanitizeRippleDrawableColor(colorStateList));
        }
    }

    public void R(boolean z) {
        this.g = z;
        Z();
    }

    public final void S(@kya mpe mpeVar) {
        this.a = mpeVar;
        rp9 rp9Var = this.b;
        if (rp9Var != null) {
            rp9Var.setShapeAppearanceModel(mpeVar);
        }
        Object obj = this.c;
        if (obj instanceof hqe) {
            ((hqe) obj).setShapeAppearanceModel(mpeVar);
        }
        q91 q91Var = this.d;
        if (q91Var != null) {
            q91Var.setShapeAppearanceModel(mpeVar);
        }
    }

    public final void T(@l1b uja ujaVar) {
        this.n = ujaVar;
    }

    public boolean U() {
        return true;
    }

    public final boolean V() {
        return !this.f || this.w.getSizeDimension() >= this.k;
    }

    public void W(@l1b k kVar, boolean z) {
        if (s()) {
            return;
        }
        Animator animator = this.m;
        if (animator != null) {
            animator.cancel();
        }
        boolean z2 = this.n == null;
        if (!shouldAnimateVisibilityChange()) {
            this.w.internalSetVisibility(0, z);
            this.w.setAlpha(1.0f);
            this.w.setScaleY(1.0f);
            this.w.setScaleX(1.0f);
            M(1.0f);
            if (kVar != null) {
                kVar.onShown();
                return;
            }
            return;
        }
        if (this.w.getVisibility() != 0) {
            this.w.setAlpha(0.0f);
            this.w.setScaleY(z2 ? 0.4f : 0.0f);
            this.w.setScaleX(z2 ? 0.4f : 0.0f);
            M(z2 ? 0.4f : 0.0f);
        }
        uja ujaVar = this.n;
        AnimatorSet animatorSetCreateAnimator = ujaVar != null ? createAnimator(ujaVar, 1.0f, 1.0f, 1.0f) : createDefaultAnimator(1.0f, 1.0f, 1.0f, S, T);
        animatorSetCreateAnimator.addListener(new b(z, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetCreateAnimator.addListener(it.next());
            }
        }
        animatorSetCreateAnimator.start();
    }

    public void X() {
        rp9 rp9Var = this.b;
        if (rp9Var != null) {
            rp9Var.setShadowCompatRotation((int) this.p);
        }
    }

    public final void Y() {
        M(this.q);
    }

    public final void Z() {
        Rect rect = this.y;
        l(rect);
        z(rect);
        this.x.setShadowPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void a0(float f2) {
        rp9 rp9Var = this.b;
        if (rp9Var != null) {
            rp9Var.setElevation(f2);
        }
    }

    public void addOnHideAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        if (this.u == null) {
            this.u = new ArrayList<>();
        }
        this.u.add(animatorListener);
    }

    public void e(@kya Animator.AnimatorListener animatorListener) {
        if (this.t == null) {
            this.t = new ArrayList<>();
        }
        this.t.add(animatorListener);
    }

    public void f(@kya j jVar) {
        if (this.v == null) {
            this.v = new ArrayList<>();
        }
        this.v.add(jVar);
    }

    public rp9 g() {
        return new rp9((mpe) fqc.checkNotNull(this.a));
    }

    public float getElevation() {
        return this.h;
    }

    @l1b
    public final Drawable h() {
        return this.e;
    }

    public boolean i() {
        return this.f;
    }

    @l1b
    public final uja j() {
        return this.o;
    }

    public float k() {
        return this.i;
    }

    public void l(@kya Rect rect) {
        int sizeDimension = this.f ? (this.k - this.w.getSizeDimension()) / 2 : 0;
        float elevation = this.g ? getElevation() + this.j : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(elevation));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(elevation * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public float m() {
        return this.j;
    }

    @l1b
    public final mpe n() {
        return this.a;
    }

    @l1b
    public final uja o() {
        return this.n;
    }

    public void p(@l1b k kVar, boolean z) {
        if (r()) {
            return;
        }
        Animator animator = this.m;
        if (animator != null) {
            animator.cancel();
        }
        if (!shouldAnimateVisibilityChange()) {
            this.w.internalSetVisibility(z ? 8 : 4, z);
            if (kVar != null) {
                kVar.onHidden();
                return;
            }
            return;
        }
        uja ujaVar = this.o;
        AnimatorSet animatorSetCreateAnimator = ujaVar != null ? createAnimator(ujaVar, 0.0f, 0.0f, 0.0f) : createDefaultAnimator(0.0f, 0.4f, 0.4f, U, V);
        animatorSetCreateAnimator.addListener(new C0251a(z, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.u;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetCreateAnimator.addListener(it.next());
            }
        }
        animatorSetCreateAnimator.start();
    }

    public void q(ColorStateList colorStateList, @l1b PorterDuff.Mode mode, ColorStateList colorStateList2, int i2) {
        rp9 rp9VarG = g();
        this.b = rp9VarG;
        rp9VarG.setTintList(colorStateList);
        if (mode != null) {
            this.b.setTintMode(mode);
        }
        this.b.setShadowColor(-12303292);
        this.b.initializeElevationOverlay(this.w.getContext());
        yrd yrdVar = new yrd(this.b.getShapeAppearanceModel());
        yrdVar.setTintList(zrd.sanitizeRippleDrawableColor(colorStateList2));
        this.c = yrdVar;
        this.e = new LayerDrawable(new Drawable[]{(Drawable) fqc.checkNotNull(this.b), yrdVar});
    }

    public boolean r() {
        if (this.w.getVisibility() == 0) {
            return this.s == 1;
        }
        return this.s != 2;
    }

    public void removeOnHideAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.u;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    public boolean s() {
        if (this.w.getVisibility() != 0) {
            return this.s == 2;
        }
        return this.s != 1;
    }

    public void t() {
        this.l.jumpToCurrentState();
    }

    public void u() {
        rp9 rp9Var = this.b;
        if (rp9Var != null) {
            sp9.setParentAbsoluteElevation(this.w, rp9Var);
        }
        if (F()) {
            this.w.getViewTreeObserver().addOnPreDrawListener(getOrCreatePreDrawListener());
        }
    }

    public void v() {
    }

    public void w() {
        ViewTreeObserver viewTreeObserver = this.w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.C = null;
        }
    }

    public void x(int[] iArr) {
        this.l.setState(iArr);
    }

    public void y(float f2, float f3, float f4) {
        Z();
        a0(f2);
    }

    public void z(@kya Rect rect) {
        fqc.checkNotNull(this.e, "Didn't initialize content background");
        if (!U()) {
            this.x.setBackgroundDrawable(this.e);
        } else {
            this.x.setBackgroundDrawable(new InsetDrawable(this.e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }
}
