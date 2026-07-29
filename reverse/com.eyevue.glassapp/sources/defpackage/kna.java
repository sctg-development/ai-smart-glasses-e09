package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mylhyl.circledialog.a;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.DialogParams;

/* JADX INFO: loaded from: classes5.dex */
public class kna extends LinearLayout implements xg1 {
    public TextView C;
    public DialogParams a;
    public ButtonParams b;
    public ButtonParams c;
    public ButtonParams d;
    public flb e;
    public TextView f;
    public TextView m;

    public kna(Context context, DialogParams dialogParams, ButtonParams buttonParams, ButtonParams buttonParams2, ButtonParams buttonParams3, flb flbVar) {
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
        TextView textView = new TextView(getContext());
        this.f = textView;
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        handleNegativeStyle();
        addView(this.f);
    }

    private void createNeutral() {
        TextView textView = new TextView(getContext());
        this.C = textView;
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        handleNeutralStyle();
        addView(this.C);
    }

    private void createPositive() {
        TextView textView = new TextView(getContext());
        this.m = textView;
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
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
        int i3 = 0;
        setOrientation(0);
        if (this.b != null) {
            createNegative();
            i = this.b.e;
            if (i == 0) {
                i = this.a.H;
            }
        } else {
            i = 0;
        }
        if (this.d != null) {
            if (this.f != null) {
                createDivider();
            }
            createNeutral();
            i2 = this.d.e;
            if (i2 == 0) {
                i2 = this.a.H;
            }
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
        }
        if (this.f != null && this.b != null) {
            int i4 = this.b.F;
            if (i4 == 0) {
                i4 = this.a.Q;
            }
            this.f.setBackground(new qx1(i, i4));
        }
        if (this.m != null && this.c != null) {
            int i5 = this.c.F;
            if (i5 == 0) {
                i5 = this.a.Q;
            }
            this.m.setBackground(new qx1(i3, i5));
        }
        if (this.C != null && this.d != null) {
            int i6 = this.d.F;
            if (i6 == 0) {
                i6 = this.a.Q;
            }
            this.C.setBackground(new qx1(i2, i6));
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
