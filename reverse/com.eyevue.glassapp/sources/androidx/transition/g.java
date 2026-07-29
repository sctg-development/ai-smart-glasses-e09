package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bpg;
import defpackage.js5;
import defpackage.kjh;
import defpackage.kya;
import defpackage.myc;
import defpackage.nrf;
import defpackage.pvg;
import defpackage.rq9;
import defpackage.tt6;
import defpackage.vfh;
import defpackage.vt6;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public class g extends q {
    public static final String Q1 = "android:changeTransform:parent";
    public static final String S1 = "android:changeTransform:intermediateParentMatrix";
    public static final String T1 = "android:changeTransform:intermediateMatrix";
    public boolean L1;
    public boolean M1;
    public Matrix N1;
    public static final String O1 = "android:changeTransform:matrix";
    public static final String P1 = "android:changeTransform:transforms";
    public static final String R1 = "android:changeTransform:parentMatrix";
    public static final String[] U1 = {O1, P1, R1};
    public static final Property<e, float[]> V1 = new a(float[].class, "nonTranslations");
    public static final Property<e, PointF> W1 = new b(PointF.class, "translations");
    public static final boolean X1 = true;

    public static class a extends Property<e, float[]> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public float[] get(e eVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(e eVar, float[] fArr) {
            eVar.c(fArr);
        }
    }

    public static class b extends Property<e, PointF> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(e eVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(e eVar, PointF pointF) {
            eVar.b(pointF);
        }
    }

    public class c extends AnimatorListenerAdapter {
        public boolean a;
        public Matrix b = new Matrix();
        public final /* synthetic */ boolean c;
        public final /* synthetic */ Matrix d;
        public final /* synthetic */ View e;
        public final /* synthetic */ f f;
        public final /* synthetic */ e m;

        public c(boolean z, Matrix matrix, View view, f fVar, e eVar) {
            this.c = z;
            this.d = matrix;
            this.e = view;
            this.f = fVar;
            this.m = eVar;
        }

        private void setCurrentMatrix(Matrix matrix) {
            this.b.set(matrix);
            this.e.setTag(R.id.transition_transform, this.b);
            this.f.restore(this.e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.a) {
                if (this.c && g.this.L1) {
                    setCurrentMatrix(this.d);
                } else {
                    this.e.setTag(R.id.transition_transform, null);
                    this.e.setTag(R.id.parent_matrix, null);
                }
            }
            kjh.f(this.e, null);
            this.f.restore(this.e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            setCurrentMatrix(this.m.a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            g.p(this.e);
        }
    }

    public static class d extends t {
        public View a;
        public tt6 b;

        public d(View view, tt6 tt6Var) {
            this.a = view;
            this.b = tt6Var;
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            qVar.removeListener(this);
            vt6.b(this.a);
            this.a.setTag(R.id.transition_transform, null);
            this.a.setTag(R.id.parent_matrix, null);
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionPause(@kya q qVar) {
            this.b.setVisibility(4);
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionResume(@kya q qVar) {
            this.b.setVisibility(0);
        }
    }

    public static class e {
        public final Matrix a = new Matrix();
        public final View b;
        public final float[] c;
        public float d;
        public float e;

        public e(View view, float[] fArr) {
            this.b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.c = fArr2;
            this.d = fArr2[2];
            this.e = fArr2[5];
            setAnimationMatrix();
        }

        private void setAnimationMatrix() {
            float[] fArr = this.c;
            fArr[2] = this.d;
            fArr[5] = this.e;
            this.a.setValues(fArr);
            kjh.f(this.b, this.a);
        }

        public Matrix a() {
            return this.a;
        }

        public void b(PointF pointF) {
            this.d = pointF.x;
            this.e = pointF.y;
            setAnimationMatrix();
        }

        public void c(float[] fArr) {
            System.arraycopy(fArr, 0, this.c, 0, fArr.length);
            setAnimationMatrix();
        }
    }

    public static class f {
        public final float a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final float f;
        public final float g;
        public final float h;

        public f(View view) {
            this.a = view.getTranslationX();
            this.b = view.getTranslationY();
            this.c = vfh.getTranslationZ(view);
            this.d = view.getScaleX();
            this.e = view.getScaleY();
            this.f = view.getRotationX();
            this.g = view.getRotationY();
            this.h = view.getRotation();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return fVar.a == this.a && fVar.b == this.b && fVar.c == this.c && fVar.d == this.d && fVar.e == this.e && fVar.f == this.f && fVar.g == this.g && fVar.h == this.h;
        }

        public int hashCode() {
            float f = this.a;
            int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.b;
            int iFloatToIntBits2 = (iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.c;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.d;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.e;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.g;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.h;
            return iFloatToIntBits7 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0);
        }

        public void restore(View view) {
            g.q(view, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }
    }

    public g() {
        this.L1 = true;
        this.M1 = true;
        this.N1 = new Matrix();
    }

    private void captureValues(bpg bpgVar) {
        View view = bpgVar.b;
        if (view.getVisibility() == 8) {
            return;
        }
        bpgVar.a.put(Q1, view.getParent());
        bpgVar.a.put(P1, new f(view));
        Matrix matrix = view.getMatrix();
        bpgVar.a.put(O1, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.M1) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            kjh.j(viewGroup, matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            bpgVar.a.put(R1, matrix2);
            bpgVar.a.put(T1, view.getTag(R.id.transition_transform));
            bpgVar.a.put(S1, view.getTag(R.id.parent_matrix));
        }
    }

    private void createGhostView(ViewGroup viewGroup, bpg bpgVar, bpg bpgVar2) {
        View view = bpgVar2.b;
        Matrix matrix = new Matrix((Matrix) bpgVar2.a.get(R1));
        kjh.k(viewGroup, matrix);
        tt6 tt6VarA = vt6.a(view, viewGroup, matrix);
        if (tt6VarA == null) {
            return;
        }
        tt6VarA.reserveEndViewTransition((ViewGroup) bpgVar.a.get(Q1), bpgVar.b);
        q qVar = this;
        while (true) {
            v vVar = qVar.g1;
            if (vVar == null) {
                break;
            } else {
                qVar = vVar;
            }
        }
        qVar.addListener(new d(view, tt6VarA));
        if (X1) {
            View view2 = bpgVar.b;
            if (view2 != bpgVar2.b) {
                kjh.h(view2, 0.0f);
            }
            kjh.h(view, 1.0f);
        }
    }

    private ObjectAnimator createTransformAnimator(bpg bpgVar, bpg bpgVar2, boolean z) {
        Matrix matrix = (Matrix) bpgVar.a.get(O1);
        Matrix matrix2 = (Matrix) bpgVar2.a.get(O1);
        if (matrix == null) {
            matrix = rq9.a;
        }
        if (matrix2 == null) {
            matrix2 = rq9.a;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        f fVar = (f) bpgVar2.a.get(P1);
        View view = bpgVar2.b;
        p(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        e eVar = new e(view, fArr);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(eVar, PropertyValuesHolder.ofObject(V1, new js5(new float[9]), fArr, fArr2), myc.a(W1, getPathMotion().getPath(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        c cVar = new c(z, matrix3, view, fVar, eVar);
        objectAnimatorOfPropertyValuesHolder.addListener(cVar);
        androidx.transition.a.a(objectAnimatorOfPropertyValuesHolder, cVar);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static void p(View view) {
        q(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    private boolean parentsMatch(ViewGroup viewGroup, ViewGroup viewGroup2) {
        boolean z = true;
        if (i(viewGroup) && i(viewGroup2)) {
            bpg bpgVarH = h(viewGroup, true);
            if (bpgVarH == null) {
                return false;
            }
            if (viewGroup2 != bpgVarH.b) {
                z = false;
            }
        } else if (viewGroup != viewGroup2) {
            z = false;
        }
        return z;
    }

    public static void q(View view, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        vfh.setTranslationZ(view, f4);
        view.setScaleX(f5);
        view.setScaleY(f6);
        view.setRotationX(f7);
        view.setRotationY(f8);
        view.setRotation(f9);
    }

    private void setMatricesForParent(bpg bpgVar, bpg bpgVar2) {
        Matrix matrix = (Matrix) bpgVar2.a.get(R1);
        bpgVar2.b.setTag(R.id.parent_matrix, matrix);
        Matrix matrix2 = this.N1;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) bpgVar.a.get(O1);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            bpgVar.a.put(O1, matrix3);
        }
        matrix3.postConcat((Matrix) bpgVar.a.get(R1));
        matrix3.postConcat(matrix2);
    }

    @Override // androidx.transition.q
    public void captureEndValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
    }

    @Override // androidx.transition.q
    public void captureStartValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
        if (X1) {
            return;
        }
        ((ViewGroup) bpgVar.b.getParent()).startViewTransition(bpgVar.b);
    }

    @Override // androidx.transition.q
    public Animator createAnimator(@kya ViewGroup viewGroup, bpg bpgVar, bpg bpgVar2) {
        if (bpgVar == null || bpgVar2 == null || !bpgVar.a.containsKey(Q1) || !bpgVar2.a.containsKey(Q1)) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) bpgVar.a.get(Q1);
        boolean z = this.M1 && !parentsMatch(viewGroup2, (ViewGroup) bpgVar2.a.get(Q1));
        Matrix matrix = (Matrix) bpgVar.a.get(T1);
        if (matrix != null) {
            bpgVar.a.put(O1, matrix);
        }
        Matrix matrix2 = (Matrix) bpgVar.a.get(S1);
        if (matrix2 != null) {
            bpgVar.a.put(R1, matrix2);
        }
        if (z) {
            setMatricesForParent(bpgVar, bpgVar2);
        }
        ObjectAnimator objectAnimatorCreateTransformAnimator = createTransformAnimator(bpgVar, bpgVar2, z);
        if (z && objectAnimatorCreateTransformAnimator != null && this.L1) {
            createGhostView(viewGroup, bpgVar, bpgVar2);
        } else if (!X1) {
            viewGroup2.endViewTransition(bpgVar.b);
        }
        return objectAnimatorCreateTransformAnimator;
    }

    public boolean getReparent() {
        return this.M1;
    }

    public boolean getReparentWithOverlay() {
        return this.L1;
    }

    @Override // androidx.transition.q
    public String[] getTransitionProperties() {
        return U1;
    }

    public void setReparent(boolean z) {
        this.M1 = z;
    }

    public void setReparentWithOverlay(boolean z) {
        this.L1 = z;
    }

    @nrf({"RestrictedApi"})
    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L1 = true;
        this.M1 = true;
        this.N1 = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.L1 = pvg.getNamedBoolean(typedArrayObtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.M1 = pvg.getNamedBoolean(typedArrayObtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
