package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bpg;
import defpackage.kjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.myc;
import defpackage.nrf;
import defpackage.pvg;
import defpackage.q2c;
import defpackage.rcd;
import defpackage.tgh;
import defpackage.u2b;
import defpackage.vfh;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class c extends q {
    public static final String O1 = "android:changeBounds:bounds";
    public static final String P1 = "android:changeBounds:clip";
    public static final String Q1 = "android:changeBounds:parent";
    public static final String R1 = "android:changeBounds:windowX";
    public static final String S1 = "android:changeBounds:windowY";
    public static final String[] T1 = {O1, P1, Q1, R1, S1};
    public static final Property<Drawable, PointF> U1 = new b(PointF.class, "boundsOrigin");
    public static final Property<k, PointF> V1 = new C0184c(PointF.class, "topLeft");
    public static final Property<k, PointF> W1 = new d(PointF.class, "bottomRight");
    public static final Property<View, PointF> X1 = new e(PointF.class, "bottomRight");
    public static final Property<View, PointF> Y1 = new f(PointF.class, "topLeft");
    public static final Property<View, PointF> Z1 = new g(PointF.class, com.eyevue.glassapp.view.photo.a.r);
    public static rcd a2 = new rcd();
    public int[] L1;
    public boolean M1;
    public boolean N1;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ BitmapDrawable b;
        public final /* synthetic */ View c;
        public final /* synthetic */ float d;

        public a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            this.a = viewGroup;
            this.b = bitmapDrawable;
            this.c = view;
            this.d = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kjh.b(this.a).remove(this.b);
            kjh.h(this.c, this.d);
        }
    }

    public static class b extends Property<Drawable, PointF> {
        public Rect a;

        public b(Class cls, String str) {
            super(cls, str);
            this.a = new Rect();
        }

        @Override // android.util.Property
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.a);
            Rect rect = this.a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.a);
            this.a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.a);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.c$c, reason: collision with other inner class name */
    public static class C0184c extends Property<k, PointF> {
        public C0184c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(k kVar, PointF pointF) {
            kVar.b(pointF);
        }
    }

    public static class d extends Property<k, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    public static class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            kjh.g(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    public static class f extends Property<View, PointF> {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            kjh.g(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    public static class g extends Property<View, PointF> {
        public g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            kjh.g(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    public class h extends AnimatorListenerAdapter {
        public final /* synthetic */ k a;
        private k mViewBounds;

        public h(k kVar) {
            this.a = kVar;
            this.mViewBounds = kVar;
        }
    }

    public class i extends AnimatorListenerAdapter {
        public boolean a;
        public final /* synthetic */ View b;
        public final /* synthetic */ Rect c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        public i(View view, Rect rect, int i, int i2, int i3, int i4) {
            this.b = view;
            this.c = rect;
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.m = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            vfh.setClipBounds(this.b, this.c);
            kjh.g(this.b, this.d, this.e, this.f, this.m);
        }
    }

    public class j extends t {
        public boolean a = false;
        public final /* synthetic */ ViewGroup b;

        public j(ViewGroup viewGroup) {
            this.b = viewGroup;
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionCancel(@kya q qVar) {
            tgh.c(this.b, false);
            this.a = true;
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            if (!this.a) {
                tgh.c(this.b, false);
            }
            qVar.removeListener(this);
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionPause(@kya q qVar) {
            tgh.c(this.b, false);
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionResume(@kya q qVar) {
            tgh.c(this.b, true);
        }
    }

    public static class k {
        public int a;
        public int b;
        public int c;
        public int d;
        public View e;
        public int f;
        public int g;

        public k(View view) {
            this.e = view;
        }

        private void setLeftTopRightBottom() {
            kjh.g(this.e, this.a, this.b, this.c, this.d);
            this.f = 0;
            this.g = 0;
        }

        public void a(PointF pointF) {
            this.c = Math.round(pointF.x);
            this.d = Math.round(pointF.y);
            int i = this.g + 1;
            this.g = i;
            if (this.f == i) {
                setLeftTopRightBottom();
            }
        }

        public void b(PointF pointF) {
            this.a = Math.round(pointF.x);
            this.b = Math.round(pointF.y);
            int i = this.f + 1;
            this.f = i;
            if (i == this.g) {
                setLeftTopRightBottom();
            }
        }
    }

    public c() {
        this.L1 = new int[2];
        this.M1 = false;
        this.N1 = false;
    }

    private void captureValues(bpg bpgVar) {
        View view = bpgVar.b;
        if (!vfh.isLaidOut(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        bpgVar.a.put(O1, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        bpgVar.a.put(Q1, bpgVar.b.getParent());
        if (this.N1) {
            bpgVar.b.getLocationInWindow(this.L1);
            bpgVar.a.put(R1, Integer.valueOf(this.L1[0]));
            bpgVar.a.put(S1, Integer.valueOf(this.L1[1]));
        }
        if (this.M1) {
            bpgVar.a.put(P1, vfh.getClipBounds(view));
        }
    }

    private boolean parentMatches(View view, View view2) {
        if (!this.N1) {
            return true;
        }
        bpg bpgVarH = h(view, true);
        if (bpgVarH == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == bpgVarH.b) {
            return true;
        }
        return false;
    }

    @Override // androidx.transition.q
    public void captureEndValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
    }

    @Override // androidx.transition.q
    public void captureStartValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
    }

    @Override // androidx.transition.q
    @l1b
    public Animator createAnimator(@kya ViewGroup viewGroup, @l1b bpg bpgVar, @l1b bpg bpgVar2) {
        int i2;
        View view;
        ObjectAnimator objectAnimatorA;
        int i3;
        ObjectAnimator objectAnimator;
        Animator animatorB;
        if (bpgVar == null || bpgVar2 == null) {
            return null;
        }
        Map<String, Object> map = bpgVar.a;
        Map<String, Object> map2 = bpgVar2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get(Q1);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(Q1);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = bpgVar2.b;
        if (!parentMatches(viewGroup2, viewGroup3)) {
            int iIntValue = ((Integer) bpgVar.a.get(R1)).intValue();
            int iIntValue2 = ((Integer) bpgVar.a.get(S1)).intValue();
            int iIntValue3 = ((Integer) bpgVar2.a.get(R1)).intValue();
            int iIntValue4 = ((Integer) bpgVar2.a.get(S1)).intValue();
            if (iIntValue == iIntValue3 && iIntValue2 == iIntValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.L1);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(bitmapCreateBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            float fC = kjh.c(view2);
            kjh.h(view2, 0.0f);
            kjh.b(viewGroup).add(bitmapDrawable);
            q2c pathMotion = getPathMotion();
            int[] iArr = this.L1;
            int i4 = iArr[0];
            int i5 = iArr[1];
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, myc.a(U1, pathMotion.getPath(iIntValue - i4, iIntValue2 - i5, iIntValue3 - i4, iIntValue4 - i5)));
            objectAnimatorOfPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, fC));
            return objectAnimatorOfPropertyValuesHolder;
        }
        Rect rect = (Rect) bpgVar.a.get(O1);
        Rect rect2 = (Rect) bpgVar2.a.get(O1);
        int i6 = rect.left;
        int i7 = rect2.left;
        int i8 = rect.top;
        int i9 = rect2.top;
        int i10 = rect.right;
        int i11 = rect2.right;
        int i12 = rect.bottom;
        int i13 = rect2.bottom;
        int i14 = i10 - i6;
        int i15 = i12 - i8;
        int i16 = i11 - i7;
        int i17 = i13 - i9;
        Rect rect3 = (Rect) bpgVar.a.get(P1);
        Rect rect4 = (Rect) bpgVar2.a.get(P1);
        if ((i14 == 0 || i15 == 0) && (i16 == 0 || i17 == 0)) {
            i2 = 0;
        } else {
            i2 = (i6 == i7 && i8 == i9) ? 0 : 1;
            if (i10 != i11 || i12 != i13) {
                i2++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i2++;
        }
        if (i2 <= 0) {
            return null;
        }
        if (this.M1) {
            kjh.g(view, i6, i8, Math.max(i14, i16) + i6, Math.max(i15, i17) + i8);
            if (i6 == i7 && i8 == i9) {
                objectAnimatorA = null;
            } else {
                view = view2;
                objectAnimatorA = u2b.a(view, Z1, getPathMotion().getPath(i6, i8, i7, i9));
            }
            if (rect3 == null) {
                i3 = 0;
                rect3 = new Rect(0, 0, i14, i15);
            } else {
                i3 = 0;
            }
            Rect rect5 = rect4 == null ? new Rect(i3, i3, i16, i17) : rect4;
            if (rect3.equals(rect5)) {
                objectAnimator = null;
            } else {
                vfh.setClipBounds(view, rect3);
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", a2, rect3, rect5);
                objectAnimatorOfObject.addListener(new i(view, rect4, i7, i9, i11, i13));
                objectAnimator = objectAnimatorOfObject;
            }
            animatorB = w.b(objectAnimatorA, objectAnimator);
        } else {
            kjh.g(view, i6, i8, i10, i12);
            if (i2 != 2) {
                animatorB = (i6 == i7 && i8 == i9) ? u2b.a(view, X1, getPathMotion().getPath(i10, i12, i11, i13)) : u2b.a(view, Y1, getPathMotion().getPath(i6, i8, i7, i9));
            } else if (i14 == i16 && i15 == i17) {
                animatorB = u2b.a(view, Z1, getPathMotion().getPath(i6, i8, i7, i9));
            } else {
                k kVar = new k(view);
                ObjectAnimator objectAnimatorA2 = u2b.a(kVar, V1, getPathMotion().getPath(i6, i8, i7, i9));
                ObjectAnimator objectAnimatorA3 = u2b.a(kVar, W1, getPathMotion().getPath(i10, i12, i11, i13));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new h(kVar));
                animatorB = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            tgh.c(viewGroup4, true);
            addListener(new j(viewGroup4));
        }
        return animatorB;
    }

    public boolean getResizeClip() {
        return this.M1;
    }

    @Override // androidx.transition.q
    @l1b
    public String[] getTransitionProperties() {
        return T1;
    }

    public void setResizeClip(boolean z) {
        this.M1 = z;
    }

    @nrf({"RestrictedApi"})
    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L1 = new int[2];
        this.M1 = false;
        this.N1 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.d);
        boolean namedBoolean = pvg.getNamedBoolean(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        typedArrayObtainStyledAttributes.recycle();
        setResizeClip(namedBoolean);
    }
}
