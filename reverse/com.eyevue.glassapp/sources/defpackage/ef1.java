package defpackage;

import android.content.Context;
import com.mylhyl.circledialog.CircleParams;

/* JADX INFO: loaded from: classes5.dex */
public final class ef1 extends af1 {
    public l81 g;

    public ef1(Context context, CircleParams circleParams) {
        super(context, circleParams);
    }

    @Override // defpackage.ze1
    public void buildBodyView() {
        d();
        e();
        if (this.g == null) {
            Context context = this.a;
            CircleParams circleParams = this.b;
            l81 l81Var = new l81(context, circleParams.H, circleParams.L, circleParams.M, circleParams.h1, circleParams.s1, circleParams.q1);
            this.g = l81Var;
            a(l81Var.getView());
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
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ void refreshTitle() {
        super.refreshTitle();
    }

    @Override // defpackage.ze1
    public l81 getBodyView() {
        return this.g;
    }
}
