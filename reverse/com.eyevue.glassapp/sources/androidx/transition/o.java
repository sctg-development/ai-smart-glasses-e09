package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import defpackage.bpg;
import defpackage.fpd;
import defpackage.kya;
import defpackage.nrf;
import defpackage.pvg;
import defpackage.vfh;
import defpackage.yse;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public class o extends a0 {
    public static final String W1 = "android:slide:screenPosition";
    public g S1;
    public int T1;
    public static final TimeInterpolator U1 = new DecelerateInterpolator();
    public static final TimeInterpolator V1 = new AccelerateInterpolator();
    public static final g X1 = new a();
    public static final g Y1 = new b();
    public static final g Z1 = new c();
    public static final g a2 = new d();
    public static final g b2 = new e();
    public static final g c2 = new f();

    public static class a extends h {
        public a() {
            super(null);
        }

        @Override // androidx.transition.o.g
        public float getGoneX(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    public static class b extends h {
        public b() {
            super(null);
        }

        @Override // androidx.transition.o.g
        public float getGoneX(ViewGroup viewGroup, View view) {
            return vfh.getLayoutDirection(viewGroup) == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    }

    public static class c extends i {
        public c() {
            super(null);
        }

        @Override // androidx.transition.o.g
        public float getGoneY(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    public static class d extends h {
        public d() {
            super(null);
        }

        @Override // androidx.transition.o.g
        public float getGoneX(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    public static class e extends h {
        public e() {
            super(null);
        }

        @Override // androidx.transition.o.g
        public float getGoneX(ViewGroup viewGroup, View view) {
            return vfh.getLayoutDirection(viewGroup) == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }

    public static class f extends i {
        public f() {
            super(null);
        }

        @Override // androidx.transition.o.g
        public float getGoneY(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    public interface g {
        float getGoneX(ViewGroup viewGroup, View view);

        float getGoneY(ViewGroup viewGroup, View view);
    }

    public static abstract class h implements g {
        private h() {
        }

        @Override // androidx.transition.o.g
        public float getGoneY(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }

        public /* synthetic */ h(a aVar) {
            this();
        }
    }

    public static abstract class i implements g {
        private i() {
        }

        @Override // androidx.transition.o.g
        public float getGoneX(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }

        public /* synthetic */ i(a aVar) {
            this();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    public o() {
        this.S1 = c2;
        this.T1 = 80;
        setSlideEdge(80);
    }

    private void captureValues(bpg bpgVar) {
        int[] iArr = new int[2];
        bpgVar.b.getLocationOnScreen(iArr);
        bpgVar.a.put(W1, iArr);
    }

    @Override // androidx.transition.a0, androidx.transition.q
    public void captureEndValues(@kya bpg bpgVar) {
        super.captureEndValues(bpgVar);
        captureValues(bpgVar);
    }

    @Override // androidx.transition.a0, androidx.transition.q
    public void captureStartValues(@kya bpg bpgVar) {
        super.captureStartValues(bpgVar);
        captureValues(bpgVar);
    }

    public int getSlideEdge() {
        return this.T1;
    }

    @Override // androidx.transition.a0
    public Animator onAppear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        if (bpgVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) bpgVar2.a.get(W1);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return x.a(view, bpgVar2, iArr[0], iArr[1], this.S1.getGoneX(viewGroup, view), this.S1.getGoneY(viewGroup, view), translationX, translationY, U1, this);
    }

    @Override // androidx.transition.a0
    public Animator onDisappear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        if (bpgVar == null) {
            return null;
        }
        int[] iArr = (int[]) bpgVar.a.get(W1);
        return x.a(view, bpgVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.S1.getGoneX(viewGroup, view), this.S1.getGoneY(viewGroup, view), V1, this);
    }

    public void setSlideEdge(int i2) {
        if (i2 == 3) {
            this.S1 = X1;
        } else if (i2 == 5) {
            this.S1 = a2;
        } else if (i2 == 48) {
            this.S1 = Z1;
        } else if (i2 == 80) {
            this.S1 = c2;
        } else if (i2 == 8388611) {
            this.S1 = Y1;
        } else {
            if (i2 != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.S1 = b2;
        }
        this.T1 = i2;
        yse yseVar = new yse();
        yseVar.setSide(i2);
        setPropagation(yseVar);
    }

    public o(int i2) {
        this.S1 = c2;
        this.T1 = 80;
        setSlideEdge(i2);
    }

    @nrf({"RestrictedApi"})
    public o(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.S1 = c2;
        this.T1 = 80;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.h);
        int namedInt = pvg.getNamedInt(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        typedArrayObtainStyledAttributes.recycle();
        setSlideEdge(namedInt);
    }
}
