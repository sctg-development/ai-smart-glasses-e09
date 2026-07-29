package defpackage;

import android.content.Context;
import com.mylhyl.circledialog.CircleParams;

/* JADX INFO: loaded from: classes5.dex */
public final class kf1 extends af1 {
    public o81 g;

    public kf1(Context context, CircleParams circleParams) {
        super(context, circleParams);
    }

    @Override // defpackage.ze1
    public void buildBodyView() {
        d();
        e();
        if (this.g == null) {
            Context context = this.a;
            CircleParams circleParams = this.b;
            o81 o81Var = new o81(context, circleParams.H, circleParams.Z, circleParams.m1);
            this.g = o81Var;
            a(o81Var);
        }
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ xg1 buildButton() {
        return super.buildButton();
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ a32 buildCloseImgView() {
        return super.buildCloseImgView();
    }

    @Override // defpackage.ze1
    public void refreshContent() {
        o81 o81Var = this.g;
        if (o81Var != null) {
            o81Var.refreshProgress();
        }
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ void refreshTitle() {
        super.refreshTitle();
    }

    @Override // defpackage.ze1
    public o81 getBodyView() {
        return this.g;
    }
}
