package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public final class lp9 extends zp9<vd5> {
    public static final float V1 = 0.8f;
    public static final float W1 = 0.3f;

    @qb0
    public static final int X1 = R.attr.motionDurationMedium4;

    @qb0
    public static final int Y1 = R.attr.motionDurationShort3;

    @qb0
    public static final int Z1 = R.attr.motionEasingEmphasizedDecelerateInterpolator;

    @qb0
    public static final int a2 = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    public lp9() {
        super(createPrimaryAnimatorProvider(), createSecondaryAnimatorProvider());
    }

    private static vd5 createPrimaryAnimatorProvider() {
        vd5 vd5Var = new vd5();
        vd5Var.setIncomingEndThreshold(0.3f);
        return vd5Var;
    }

    private static jkh createSecondaryAnimatorProvider() {
        h4e h4eVar = new h4e();
        h4eVar.setScaleOnDisappear(false);
        h4eVar.setIncomingStartScale(0.8f);
        return h4eVar;
    }

    @Override // defpackage.zp9
    public /* bridge */ /* synthetic */ void addAdditionalAnimatorProvider(@kya jkh jkhVar) {
        super.addAdditionalAnimatorProvider(jkhVar);
    }

    @Override // defpackage.zp9
    public /* bridge */ /* synthetic */ void clearAdditionalAnimatorProvider() {
        super.clearAdditionalAnimatorProvider();
    }

    @Override // defpackage.zp9
    @kya
    public /* bridge */ /* synthetic */ jkh getPrimaryAnimatorProvider() {
        return super.getPrimaryAnimatorProvider();
    }

    @Override // defpackage.zp9
    @l1b
    public /* bridge */ /* synthetic */ jkh getSecondaryAnimatorProvider() {
        return super.getSecondaryAnimatorProvider();
    }

    @Override // defpackage.zp9, androidx.transition.a0
    public /* bridge */ /* synthetic */ Animator onAppear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        return super.onAppear(viewGroup, view, bpgVar, bpgVar2);
    }

    @Override // defpackage.zp9, androidx.transition.a0
    public /* bridge */ /* synthetic */ Animator onDisappear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        return super.onDisappear(viewGroup, view, bpgVar, bpgVar2);
    }

    @Override // defpackage.zp9
    @kya
    public TimeInterpolator p(boolean z) {
        return qy.a;
    }

    @Override // defpackage.zp9
    @qb0
    public int q(boolean z) {
        return z ? X1 : Y1;
    }

    @Override // defpackage.zp9
    @qb0
    public int r(boolean z) {
        return z ? Z1 : a2;
    }

    @Override // defpackage.zp9
    public /* bridge */ /* synthetic */ boolean removeAdditionalAnimatorProvider(@kya jkh jkhVar) {
        return super.removeAdditionalAnimatorProvider(jkhVar);
    }

    @Override // defpackage.zp9
    public /* bridge */ /* synthetic */ void setSecondaryAnimatorProvider(@l1b jkh jkhVar) {
        super.setSecondaryAnimatorProvider(jkhVar);
    }
}
