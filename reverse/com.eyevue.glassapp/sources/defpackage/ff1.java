package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.mylhyl.circledialog.CircleParams;
import com.mylhyl.circledialog.a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ff1 extends af1 {
    public b48 g;

    public ff1(Context context, CircleParams circleParams) {
        super(context, circleParams);
    }

    @Override // defpackage.af1, defpackage.ze1
    public xg1 buildButton() {
        Context context = this.a;
        CircleParams circleParams = this.b;
        a48 a48Var = new a48(context, circleParams.H, circleParams.Q, circleParams.X, circleParams.i1, circleParams.r1);
        this.c.addView(a48Var);
        return a48Var;
    }

    @Override // defpackage.af1
    public void d() {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        CardView cardView = new CardView(this.a);
        cardView.setCardElevation(0.0f);
        cardView.setCardBackgroundColor(0);
        cardView.setRadius(a.dp2px(this.a, this.b.H.L));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        layoutParams.bottomMargin = a.dp2px(this.a, this.b.Y.Q);
        cardView.setLayoutParams(layoutParams);
        linearLayout.addView(cardView);
        cardView.addView(c());
        this.c = linearLayout;
    }

    @Override // defpackage.ze1
    public void refreshContent() {
        b48 b48Var = this.g;
        if (b48Var != null) {
            b48Var.refreshItems();
        }
    }

    @Override // defpackage.ze1
    public b48 getBodyView() {
        return this.g;
    }
}
