package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mylhyl.circledialog.CircleParams;
import com.mylhyl.circledialog.params.ItemsParams;

/* JADX INFO: loaded from: classes5.dex */
public final class hf1 extends ff1 {
    public hf1(Context context, CircleParams circleParams) {
        super(context, circleParams);
    }

    @Override // defpackage.ze1
    public void buildBodyView() {
        RecyclerView.LayoutManager layoutManager;
        d();
        e();
        if (this.g == null) {
            ItemsParams itemsParams = this.b.Y;
            this.g = new p81(this.a, itemsParams, this.b.H);
            if (itemsParams != null && itemsParams.N != null && (layoutManager = itemsParams.L) != null && itemsParams.c > 0 && (layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).getOrientation() == 0) {
                a(new fa4(this.a, 0, itemsParams.c));
            }
            a(this.g.getView());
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
