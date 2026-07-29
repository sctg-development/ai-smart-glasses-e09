package defpackage;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public final class up9 extends yp9<ikh> {
    public static final int C = 2;

    @qb0
    public static final int F = R.attr.motionDurationLong1;

    @qb0
    public static final int H = R.attr.motionEasingEmphasizedInterpolator;
    public static final int f = 0;
    public static final int m = 1;
    public final int d;
    public final boolean e;

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public up9(int i, boolean z) {
        super(createPrimaryAnimatorProvider(i, z), createSecondaryAnimatorProvider());
        this.d = i;
        this.e = z;
    }

    private static ikh createPrimaryAnimatorProvider(int i, boolean z) {
        if (i == 0) {
            return new p4f(z ? py6.c : 8388611);
        }
        if (i == 1) {
            return new p4f(z ? 80 : 48);
        }
        if (i == 2) {
            return new g4e(z);
        }
        throw new IllegalArgumentException("Invalid axis: " + i);
    }

    private static ikh createSecondaryAnimatorProvider() {
        return new yd5();
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ void addAdditionalAnimatorProvider(@kya ikh ikhVar) {
        super.addAdditionalAnimatorProvider(ikhVar);
    }

    @Override // defpackage.yp9
    @qb0
    public int b(boolean z) {
        return F;
    }

    @Override // defpackage.yp9
    @qb0
    public int c(boolean z) {
        return H;
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ void clearAdditionalAnimatorProvider() {
        super.clearAdditionalAnimatorProvider();
    }

    public int getAxis() {
        return this.d;
    }

    @Override // defpackage.yp9
    @kya
    public /* bridge */ /* synthetic */ ikh getPrimaryAnimatorProvider() {
        return super.getPrimaryAnimatorProvider();
    }

    @Override // defpackage.yp9
    @l1b
    public /* bridge */ /* synthetic */ ikh getSecondaryAnimatorProvider() {
        return super.getSecondaryAnimatorProvider();
    }

    public boolean isForward() {
        return this.e;
    }

    @Override // defpackage.yp9, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onAppear(viewGroup, view, transitionValues, transitionValues2);
    }

    @Override // defpackage.yp9, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onDisappear(viewGroup, view, transitionValues, transitionValues2);
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ boolean removeAdditionalAnimatorProvider(@kya ikh ikhVar) {
        return super.removeAdditionalAnimatorProvider(ikhVar);
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ void setSecondaryAnimatorProvider(@l1b ikh ikhVar) {
        super.setSecondaryAnimatorProvider(ikhVar);
    }
}
