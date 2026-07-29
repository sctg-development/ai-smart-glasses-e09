package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public final class np9 extends zp9<zd5> {
    public static final float V1 = 0.92f;

    @qb0
    public static final int W1 = R.attr.motionDurationLong1;

    @qb0
    public static final int X1 = R.attr.motionEasingEmphasizedInterpolator;

    public np9() {
        super(createPrimaryAnimatorProvider(), createSecondaryAnimatorProvider());
    }

    private static zd5 createPrimaryAnimatorProvider() {
        return new zd5();
    }

    private static jkh createSecondaryAnimatorProvider() {
        h4e h4eVar = new h4e();
        h4eVar.setScaleOnDisappear(false);
        h4eVar.setIncomingStartScale(0.92f);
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
    @qb0
    public int q(boolean z) {
        return W1;
    }

    @Override // defpackage.zp9
    @qb0
    public int r(boolean z) {
        return X1;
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
