package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.mylhyl.circledialog.CircleParams;
import com.mylhyl.circledialog.a;
import com.mylhyl.circledialog.params.CloseParams;
import com.mylhyl.circledialog.view.CloseImgView;

/* JADX INFO: loaded from: classes5.dex */
public abstract class af1 implements ze1 {
    public Context a;
    public CircleParams b;
    public ViewGroup c;
    public LinearLayout d;
    public ldg e;
    public xg1 f;

    public af1(Context context, CircleParams circleParams) {
        this.a = context;
        this.b = circleParams;
    }

    public final void a(View view) {
        this.d.addView(view);
    }

    public CardView b() {
        CardView cardView = new CardView(this.a);
        cardView.setCardElevation(0.0f);
        cardView.setCardBackgroundColor(0);
        cardView.setRadius(a.dp2px(this.a, this.b.H.L));
        return cardView;
    }

    @Override // defpackage.ze1
    public xg1 buildButton() {
        Context context = this.a;
        CircleParams circleParams = this.b;
        kna knaVar = new kna(context, circleParams.H, circleParams.Q, circleParams.X, circleParams.i1, circleParams.r1);
        this.f = knaVar;
        if (!knaVar.isEmpty()) {
            this.d.addView(new fa4(this.a, 0));
        }
        this.d.addView(this.f.getView());
        return this.f;
    }

    @Override // defpackage.ze1
    public a32 buildCloseImgView() {
        CloseParams closeParams = this.b.v1;
        CloseImgView closeImgView = new CloseImgView(this.a, closeParams);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i = closeParams.d;
        if (i == 351 || i == 783) {
            layoutParams.gravity = 3;
        } else if (i == 349 || i == 781) {
            layoutParams.gravity = 1;
        } else {
            layoutParams.gravity = 5;
        }
        closeImgView.setLayoutParams(layoutParams);
        int i2 = closeParams.d;
        if (i2 == 351 || i2 == 349 || i2 == 353) {
            this.d.addView(closeImgView, 0);
        } else {
            this.d.addView(closeImgView);
        }
        return closeImgView;
    }

    public LinearLayout c() {
        LinearLayout linearLayout = new LinearLayout(this.a);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        return this.d;
    }

    public void d() {
        CardView cardViewB = b();
        c();
        cardViewB.addView(this.d);
        this.c = cardViewB;
    }

    public final void e() {
        if (this.b.L != null) {
            Context context = this.a;
            CircleParams circleParams = this.b;
            ldg ldgVar = new ldg(context, circleParams.H, circleParams.L, circleParams.M, circleParams.o1);
            this.e = ldgVar;
            this.d.addView(ldgVar);
        }
    }

    public final View f(int i) {
        return LayoutInflater.from(this.a).inflate(i, (ViewGroup) this.d, false);
    }

    @Override // defpackage.ze1
    public final View getRootView() {
        return this.c;
    }

    @Override // defpackage.ze1
    public final void refreshButton() {
        xg1 xg1Var = this.f;
        if (xg1Var != null) {
            xg1Var.refreshText();
        }
    }

    @Override // defpackage.ze1
    public void refreshTitle() {
        ldg ldgVar = this.e;
        if (ldgVar != null) {
            ldgVar.refreshText();
        }
    }
}
