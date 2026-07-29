package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public final class jp9 extends zp9<h4e> {
    public static final float W1 = 0.85f;
    public final boolean V1;

    public jp9(boolean z) {
        super(createPrimaryAnimatorProvider(z), createSecondaryAnimatorProvider());
        this.V1 = z;
    }

    private static h4e createPrimaryAnimatorProvider(boolean z) {
        h4e h4eVar = new h4e(z);
        h4eVar.setOutgoingEndScale(0.85f);
        h4eVar.setIncomingStartScale(0.85f);
        return h4eVar;
    }

    private static jkh createSecondaryAnimatorProvider() {
        return new vd5();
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

    public boolean isGrowing() {
        return this.V1;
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
    public /* bridge */ /* synthetic */ boolean removeAdditionalAnimatorProvider(@kya jkh jkhVar) {
        return super.removeAdditionalAnimatorProvider(jkhVar);
    }

    @Override // defpackage.zp9
    public /* bridge */ /* synthetic */ void setSecondaryAnimatorProvider(@l1b jkh jkhVar) {
        super.setSecondaryAnimatorProvider(jkhVar);
    }
}
