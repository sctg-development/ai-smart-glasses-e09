package com.mylhyl.circledialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mylhyl.circledialog.a;
import com.mylhyl.circledialog.params.CloseParams;
import defpackage.a32;
import defpackage.fa4;

/* JADX INFO: loaded from: classes5.dex */
public class CloseImgView extends LinearLayout implements a32 {
    public CloseParams a;
    public ImageView b;

    public CloseImgView(Context context, CloseParams closeParams) {
        super(context);
        this.a = closeParams;
        init();
    }

    private void init() {
        setOrientation(1);
        setGravity(1);
        int[] iArr = this.a.c;
        if (iArr != null && iArr.length == 4) {
            setPadding(a.dp2px(getContext(), this.a.c[0]), a.dp2px(getContext(), this.a.c[1]), a.dp2px(getContext(), this.a.c[2]), a.dp2px(getContext(), this.a.c[3]));
        }
        this.b = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (this.a.b != 0) {
            int iDp2px = a.dp2px(getContext(), this.a.b);
            layoutParams.height = iDp2px;
            layoutParams.width = iDp2px;
        }
        int i = this.a.a;
        if (i != 0) {
            this.b.setImageResource(i);
        }
        this.b.setLayoutParams(layoutParams);
        this.b.setAdjustViewBounds(true);
        if (this.a.e > 0) {
            fa4 fa4Var = new fa4(getContext());
            fa4Var.setBgColor(this.a.m);
            addView(fa4Var, new LinearLayout.LayoutParams(a.dp2px(getContext(), this.a.e), a.dp2px(getContext(), this.a.f)));
        }
        int i2 = this.a.d;
        if (i2 == 351 || i2 == 349 || i2 == 353) {
            addView(this.b, 0);
        } else {
            addView(this.b);
        }
    }

    @Override // defpackage.a32
    public View getView() {
        return this;
    }

    @Override // defpackage.a32
    public void regOnCloseClickListener(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }
}
