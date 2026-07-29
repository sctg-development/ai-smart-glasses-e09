package defpackage;

import android.content.Context;
import com.mylhyl.circledialog.CircleParams;

/* JADX INFO: loaded from: classes5.dex */
public final class gf1 extends ff1 {
    public gf1(Context context, CircleParams circleParams) {
        super(context, circleParams);
    }

    @Override // defpackage.ze1
    public void buildBodyView() {
        d();
        e();
        if (this.g == null) {
            Context context = this.a;
            CircleParams circleParams = this.b;
            m81 m81Var = new m81(context, circleParams.H, circleParams.Y);
            this.g = m81Var;
            a(m81Var.getView());
        }
    }

    @Override // defpackage.ff1, defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ xg1 buildButton() {
        return super.buildButton();
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ a32 buildCloseImgView() {
        return super.buildCloseImgView();
    }

    @Override // defpackage.ff1, defpackage.ze1
    public /* bridge */ /* synthetic */ b48 getBodyView() {
        return super.getBodyView();
    }

    @Override // defpackage.ff1, defpackage.ze1
    public /* bridge */ /* synthetic */ void refreshContent() {
        super.refreshContent();
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ void refreshTitle() {
        super.refreshTitle();
    }
}
