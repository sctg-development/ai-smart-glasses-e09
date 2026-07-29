package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.mylhyl.circledialog.a;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.LottieParams;

/* JADX INFO: loaded from: classes5.dex */
public final class n81 extends LinearLayout {
    public LottieAnimationView a;
    public TextView b;
    public DialogParams c;
    public LottieParams d;
    public hlb e;

    public n81(Context context, DialogParams dialogParams, LottieParams lottieParams, hlb hlbVar) {
        super(context);
        this.c = dialogParams;
        this.d = lottieParams;
        this.e = hlbVar;
        init();
    }

    private void createLottieView() {
        this.a = new LottieAnimationView(getContext());
        int iDp2px = a.dp2px(getContext(), this.d.e);
        int iDp2px2 = a.dp2px(getContext(), this.d.d);
        if (iDp2px <= 0) {
            iDp2px = -2;
        }
        if (iDp2px2 <= 0) {
            iDp2px2 = -2;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDp2px, iDp2px2);
        int[] iArr = this.d.a;
        if (iArr != null) {
            layoutParams.setMargins(a.dp2px(getContext(), iArr[0]), a.dp2px(getContext(), iArr[1]), a.dp2px(getContext(), iArr[2]), a.dp2px(getContext(), iArr[3]));
        }
        layoutParams.gravity = 17;
        int i = this.d.f;
        if (i != 0) {
            this.a.setAnimation(i);
        }
        if (!TextUtils.isEmpty(this.d.m)) {
            this.a.setAnimation(this.d.m);
        }
        if (this.d.C) {
            this.a.playAnimation();
        }
        if (this.d.F) {
            this.a.setRepeatCount(-1);
        }
        addView(this.a, layoutParams);
    }

    @l1b
    private void createText() {
        if (TextUtils.isEmpty(this.d.H)) {
            return;
        }
        this.b = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int[] iArr = this.d.c;
        if (iArr != null) {
            layoutParams.setMargins(a.dp2px(getContext(), iArr[0]), a.dp2px(getContext(), iArr[1]), a.dp2px(getContext(), iArr[2]), a.dp2px(getContext(), iArr[3]));
        }
        this.b.setText(this.d.H);
        this.b.setTextSize(this.d.N);
        this.b.setTextColor(this.d.M);
        TextView textView = this.b;
        textView.setTypeface(textView.getTypeface(), this.d.Q);
        int[] iArr2 = this.d.b;
        if (iArr2 != null) {
            this.b.setPadding(a.dp2px(getContext(), iArr2[0]), a.dp2px(getContext(), iArr2[1]), a.dp2px(getContext(), iArr2[2]), a.dp2px(getContext(), iArr2[3]));
        }
        addView(this.b, layoutParams);
    }

    private void init() {
        setOrientation(1);
        int i = this.d.L;
        if (i == 0) {
            i = this.c.H;
        }
        setBackgroundColor(i);
        createLottieView();
        createText();
        hlb hlbVar = this.e;
        if (hlbVar != null) {
            hlbVar.onCreateLottieView(this.a, this.b);
        }
    }
}
