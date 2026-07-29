package defpackage;

import android.R;
import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mylhyl.circledialog.a;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.SubTitleParams;
import com.mylhyl.circledialog.params.TitleParams;

/* JADX INFO: loaded from: classes5.dex */
public final class ldg extends LinearLayout {
    public klb C;
    public RelativeLayout a;
    public ImageView b;
    public TextView c;
    public TextView d;
    public DialogParams e;
    public TitleParams f;
    public SubTitleParams m;

    public ldg(Context context, DialogParams dialogParams, TitleParams titleParams, SubTitleParams subTitleParams, klb klbVar) {
        super(context);
        this.e = dialogParams;
        this.f = titleParams;
        this.m = subTitleParams;
        this.C = klbVar;
        init();
    }

    @l1b
    private void createSubTitle() {
        if (this.m != null) {
            TextView textView = new TextView(getContext());
            this.d = textView;
            textView.setGravity(17);
            setSubTitleBg(this.d, this.m.f, this.e.H);
            this.d.setGravity(this.m.m);
            if (this.m.c != 0) {
                this.d.setHeight(a.dp2px(getContext(), this.m.c));
            }
            this.d.setTextColor(this.m.e);
            this.d.setTextSize(this.m.d);
            this.d.setText(this.m.a);
            int[] iArr = this.m.b;
            if (iArr != null) {
                this.d.setPadding(a.dp2px(getContext(), iArr[0]), a.dp2px(getContext(), iArr[1]), a.dp2px(getContext(), iArr[2]), a.dp2px(getContext(), iArr[3]));
            }
            TextView textView2 = this.d;
            textView2.setTypeface(textView2.getTypeface(), this.m.C);
            addView(this.d);
        }
    }

    @kya
    private void createTitle() {
        TextView textView = new TextView(getContext());
        this.c = textView;
        textView.setGravity(17);
        this.c.setId(R.id.title);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.c.setLayoutParams(layoutParams);
        if (this.f.c != 0) {
            this.c.setHeight(a.dp2px(getContext(), this.f.c));
        }
        this.c.setTextColor(this.f.e);
        this.c.setTextSize(this.f.d);
        this.c.setText(this.f.a);
        int[] iArr = this.f.b;
        if (iArr != null) {
            this.c.setPadding(a.dp2px(getContext(), iArr[0]), a.dp2px(getContext(), iArr[1]), a.dp2px(getContext(), iArr[2]), a.dp2px(getContext(), iArr[3]));
        }
        TextView textView2 = this.c;
        textView2.setTypeface(textView2.getTypeface(), this.f.C);
        this.a.addView(this.c);
        addView(this.a);
    }

    @kya
    private void createTitleIcon() {
        this.b = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(0, R.id.title);
        layoutParams.addRule(15);
        this.b.setLayoutParams(layoutParams);
        int i = this.f.F;
        if (i != 0) {
            this.b.setImageResource(i);
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        this.a.addView(this.b);
    }

    private void createTitleLayout() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.a = relativeLayout;
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.a.setGravity(this.f.m);
        this.a.setPadding(50, 0, 50, 0);
        int i = this.f.f;
        if (i == 0) {
            i = this.e.H;
        }
        this.a.setBackgroundColor(i);
    }

    private void init() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        createTitleLayout();
        createTitleIcon();
        createTitle();
        createSubTitle();
        klb klbVar = this.C;
        if (klbVar != null) {
            klbVar.onCreateTitle(this.b, this.c, this.d);
        }
    }

    private void setSubTitleBg(TextView textView, int i, int i2) {
        if (i == 0) {
            i = i2;
        }
        textView.setBackgroundColor(i);
    }

    public void refreshText() {
        TextView textView;
        TitleParams titleParams = this.f;
        if (titleParams == null || (textView = this.c) == null) {
            return;
        }
        textView.setText(titleParams.a);
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setText(this.m.a);
        }
    }
}
