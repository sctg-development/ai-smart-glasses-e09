package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mylhyl.circledialog.a;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.DialogParams;

/* JADX INFO: loaded from: classes5.dex */
public final class a48 extends LinearLayout implements xg1 {
    public TextView C;
    public DialogParams a;
    public ButtonParams b;
    public ButtonParams c;
    public ButtonParams d;
    public flb e;
    public TextView f;
    public TextView m;

    public a48(Context context, DialogParams dialogParams, ButtonParams buttonParams, ButtonParams buttonParams2, ButtonParams buttonParams3, flb flbVar) {
        super(context);
        this.a = dialogParams;
        this.b = buttonParams;
        this.c = buttonParams2;
        this.d = buttonParams3;
        this.e = flbVar;
        init();
    }

    private void createDivider() {
        addView(new fa4(getContext()));
    }

    private void createNegative() {
        this.f = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        if (this.b.a > 0) {
            layoutParams.topMargin = a.dp2px(getContext(), this.b.a);
        }
        this.f.setLayoutParams(layoutParams);
        handleNegativeStyle();
        addView(this.f);
    }

    private void createNeutral() {
        this.C = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        if (this.d.a > 0) {
            layoutParams.topMargin = a.dp2px(getContext(), this.b.a);
        }
        this.C.setLayoutParams(layoutParams);
        handleNeutralStyle();
        addView(this.C);
    }

    private void createPositive() {
        this.m = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        if (this.c.a > 0) {
            layoutParams.topMargin = a.dp2px(getContext(), this.c.a);
        }
        this.m.setLayoutParams(layoutParams);
        handlePositiveStyle();
        addView(this.m);
    }

    private void handleNegativeStyle() {
        this.f.setGravity(17);
        this.f.setText(this.b.f);
        this.f.setEnabled(!this.b.m);
        TextView textView = this.f;
        ButtonParams buttonParams = this.b;
        textView.setTextColor(buttonParams.m ? buttonParams.C : buttonParams.b);
        this.f.setTextSize(this.b.c);
        this.f.setHeight(a.dp2px(getContext(), this.b.d));
        TextView textView2 = this.f;
        textView2.setTypeface(textView2.getTypeface(), this.b.H);
    }

    private void handleNeutralStyle() {
        this.C.setGravity(17);
        this.C.setText(this.d.f);
        this.C.setEnabled(!this.d.m);
        TextView textView = this.C;
        ButtonParams buttonParams = this.d;
        textView.setTextColor(buttonParams.m ? buttonParams.C : buttonParams.b);
        this.C.setTextSize(this.d.c);
        this.C.setHeight(a.dp2px(getContext(), this.d.d));
        TextView textView2 = this.C;
        textView2.setTypeface(textView2.getTypeface(), this.d.H);
    }

    private void handlePositiveStyle() {
        this.m.setGravity(17);
        this.m.setText(this.c.f);
        this.m.setEnabled(!this.c.m);
        TextView textView = this.m;
        ButtonParams buttonParams = this.c;
        textView.setTextColor(buttonParams.m ? buttonParams.C : buttonParams.b);
        this.m.setTextSize(this.c.c);
        this.m.setHeight(a.dp2px(getContext(), this.c.d));
        TextView textView2 = this.m;
        textView2.setTypeface(textView2.getTypeface(), this.c.H);
    }

    private void init() {
        int i;
        int i2;
        int i3;
        int iDp2px = a.dp2px(getContext(), this.a.L);
        if (this.b != null) {
            createNegative();
            int i4 = this.b.e;
            if (i4 == 0) {
                i4 = this.a.H;
            }
            i = i4;
        } else {
            i = 0;
        }
        if (this.d != null) {
            if (this.f != null) {
                createDivider();
            }
            createNeutral();
            int i5 = this.d.e;
            if (i5 == 0) {
                i5 = this.a.H;
            }
            i2 = i5;
        } else {
            i2 = 0;
        }
        if (this.c != null) {
            if (this.C != null || this.f != null) {
                createDivider();
            }
            createPositive();
            i3 = this.c.e;
            if (i3 == 0) {
                i3 = this.a.H;
            }
        } else {
            i3 = 0;
        }
        if (this.f != null && this.b != null) {
            int i6 = (this.C == null && this.m == null) ? iDp2px : 0;
            int i7 = this.b.F;
            if (i7 == 0) {
                i7 = this.a.Q;
            }
            this.f.setBackground(new qx1(i, i7, iDp2px, i6, i6, iDp2px));
        }
        if (this.m != null && this.c != null) {
            int i8 = (this.f == null && this.C == null) ? iDp2px : 0;
            int i9 = this.c.F;
            if (i9 == 0) {
                i9 = this.a.Q;
            }
            this.m.setBackground(new qx1(i3, i9, i8, iDp2px, iDp2px, i8));
        }
        if (this.C != null && this.d != null) {
            int i10 = this.f == null ? iDp2px : 0;
            int i11 = this.m == null ? iDp2px : 0;
            int i12 = this.d.F;
            if (i12 == 0) {
                i12 = this.a.Q;
            }
            this.C.setBackground(new qx1(i2, i12, i10, i11, i11, i10));
        }
        flb flbVar = this.e;
        if (flbVar != null) {
            flbVar.onCreateButton(this.f, this.m, this.C);
        }
    }

    @Override // defpackage.xg1
    public View getView() {
        return this;
    }

    @Override // defpackage.xg1
    public boolean isEmpty() {
        return this.b == null && this.c == null && this.d == null;
    }

    @Override // defpackage.xg1
    public void refreshText() {
        if (this.b != null && this.f != null) {
            handleNegativeStyle();
        }
        if (this.c != null && this.m != null) {
            handlePositiveStyle();
        }
        if (this.d == null || this.C == null) {
            return;
        }
        handleNeutralStyle();
    }

    @Override // defpackage.xg1
    public void regNegativeListener(View.OnClickListener onClickListener) {
        TextView textView = this.f;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }

    @Override // defpackage.xg1
    public void regNeutralListener(View.OnClickListener onClickListener) {
        TextView textView = this.C;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }

    @Override // defpackage.xg1
    public void regPositiveListener(View.OnClickListener onClickListener) {
        TextView textView = this.m;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }
}
