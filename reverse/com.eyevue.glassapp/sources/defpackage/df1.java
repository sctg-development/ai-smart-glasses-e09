package defpackage;

import android.content.Context;
import android.view.View;
import com.mylhyl.circledialog.CircleParams;

/* JADX INFO: loaded from: classes5.dex */
public final class df1 extends af1 {
    public View g;

    public df1(Context context, CircleParams circleParams) {
        super(context, circleParams);
    }

    @Override // defpackage.ze1
    public void buildBodyView() {
        d();
        e();
        if (this.g == null) {
            CircleParams circleParams = this.b;
            int i = circleParams.j1;
            if (i != 0) {
                this.g = f(i);
            } else {
                this.g = circleParams.k1;
            }
            View view = this.g;
            if (view != null) {
                a(view);
            }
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
    public View getBodyView() {
        return this.g;
    }
}
