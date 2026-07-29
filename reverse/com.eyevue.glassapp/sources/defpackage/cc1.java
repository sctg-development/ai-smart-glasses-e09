package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
public final class cc1 {

    @dza
    public static final uzc<bc1> a = vn2.compositionLocalWithComputedDefaultOf(a.a);

    @dza
    public static final bc1 b = new b();

    public static final class a extends ah8 implements gm6<rn2, bc1> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final bc1 invoke(@dza rn2 rn2Var) {
            return !((Context) rn2Var.getCurrentValue(AndroidCompositionLocals_androidKt.getLocalContext())).getPackageManager().hasSystemFeature("android.software.leanback") ? bc1.a.getDefaultBringIntoViewSpec$foundation_release() : cc1.getPivotBringIntoViewSpec();
        }
    }

    public static final class b implements bc1 {
        public final float c;
        public final float b = 0.3f;

        @dza
        public final my<Float> d = ny.tween$default(125, 0, new b93(0.25f, 0.1f, 0.25f, 1.0f), 2, null);

        @Override // defpackage.bc1
        public float calculateScrollDistance(float f, float f2, float f3) {
            float fAbs = Math.abs((f2 + f) - f);
            boolean z = fAbs <= f3;
            float f4 = (this.b * f3) - (this.c * fAbs);
            float f5 = f3 - f4;
            if (z && f5 < fAbs) {
                f4 = f3 - fAbs;
            }
            return f - f4;
        }

        public final float getChildFraction() {
            return this.c;
        }

        public final float getParentFraction() {
            return this.b;
        }

        @Override // defpackage.bc1
        @dza
        public my<Float> getScrollAnimationSpec() {
            return this.d;
        }
    }

    @dza
    @u55
    public static final uzc<bc1> getLocalBringIntoViewSpec() {
        return a;
    }

    @u55
    public static /* synthetic */ void getLocalBringIntoViewSpec$annotations() {
    }

    @dza
    public static final bc1 getPivotBringIntoViewSpec() {
        return b;
    }

    public static /* synthetic */ void getPivotBringIntoViewSpec$annotations() {
    }
}
