package defpackage;

import android.content.Context;
import com.mylhyl.circledialog.CircleParams;

/* JADX INFO: loaded from: classes5.dex */
public final class cf1 extends af1 {
    public q81 g;

    public cf1(Context context, CircleParams circleParams) {
        super(context, circleParams);
    }

    @Override // defpackage.ze1
    public void buildBodyView() {
        d();
        e();
        if (this.g == null) {
            Context context = this.a;
            CircleParams circleParams = this.b;
            q81 q81Var = new q81(context, circleParams.H, circleParams.N, circleParams.p1);
            this.g = q81Var;
            a(q81Var);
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
        q81 q81Var = this.g;
        if (q81Var != null) {
            q81Var.refreshText();
        }
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ void refreshTitle() {
        super.refreshTitle();
    }

    @Override // defpackage.ze1
    public q81 getBodyView() {
        return this.g;
    }
}
