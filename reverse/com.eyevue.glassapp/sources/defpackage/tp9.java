package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public final class tp9 extends zp9<jkh> {
    public static final int X1 = 0;
    public static final int Y1 = 1;
    public static final int Z1 = 2;

    @qb0
    public static final int a2 = R.attr.motionDurationLong1;

    @qb0
    public static final int b2 = R.attr.motionEasingEmphasizedInterpolator;
    public final int V1;
    public final boolean W1;

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public tp9(int i, boolean z) {
        super(createPrimaryAnimatorProvider(i, z), createSecondaryAnimatorProvider());
        this.V1 = i;
        this.W1 = z;
    }

    private static jkh createPrimaryAnimatorProvider(int i, boolean z) {
        if (i == 0) {
            return new q4f(z ? py6.c : 8388611);
        }
        if (i == 1) {
            return new q4f(z ? 80 : 48);
        }
        if (i == 2) {
            return new h4e(z);
        }
        throw new IllegalArgumentException("Invalid axis: " + i);
    }

    private static jkh createSecondaryAnimatorProvider() {
        return new zd5();
    }

    @Override // defpackage.zp9
    public /* bridge */ /* synthetic */ void addAdditionalAnimatorProvider(@kya jkh jkhVar) {
        super.addAdditionalAnimatorProvider(jkhVar);
    }

    @Override // defpackage.zp9
    public /* bridge */ /* synthetic */ void clearAdditionalAnimatorProvider() {
        super.clearAdditionalAnimatorProvider();
    }

    public int getAxis() {
        return this.V1;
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

    public boolean isForward() {
        return this.W1;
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
        return a2;
    }

    @Override // defpackage.zp9
    @qb0
    public int r(boolean z) {
        return b2;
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
