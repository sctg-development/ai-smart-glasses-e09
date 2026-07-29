package com.watchfun.voicenotes.widget.toolbar;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.base.BaseActivity;
import com.watchfun.voicenotes.R;
import defpackage.f9h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mh8;
import defpackage.o5f;
import defpackage.qb0;
import defpackage.seg;
import defpackage.tkf;

/* JADX INFO: loaded from: classes6.dex */
public class ToolBar extends FrameLayout implements View.OnClickListener {
    public seg a;
    public int b;
    public int c;

    public ToolBar(@kya Context context) {
        super(context);
        this.b = 0;
        this.c = 0;
        mh8.setLanguage(context);
        init(context);
    }

    private void init(Context context) {
        seg segVarInflate = seg.inflate(LayoutInflater.from(context));
        this.a = segVarInflate;
        addView(segVarInflate.getRoot());
        this.a.b.setOnClickListener(this);
        showLeftIcon();
    }

    public static BaseActivity scanForBaseActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof BaseActivity) {
            return (BaseActivity) context;
        }
        if (context instanceof ContextWrapper) {
            return scanForBaseActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public TextView getTitleTextView() {
        return this.a.d;
    }

    public void hideAllView() {
        hideLeftIvon();
        hideContent();
        hideBottomLine();
    }

    public void hideBottomLine() {
        this.a.e.setVisibility(8);
    }

    public void hideContent() {
        this.a.c.setVisibility(8);
        this.a.e.setVisibility(8);
    }

    public void hideLeftIvon() {
        this.a.b.setVisibility(4);
        int iDip2px = f9h.dip2px(14);
        this.b = iDip2px;
        this.a.d.setPadding(iDip2px, 0, this.c, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        BaseActivity baseActivityScanForBaseActivity;
        if (view.getId() != R.id.iv_back || (baseActivityScanForBaseActivity = scanForBaseActivity(getContext())) == null) {
            return;
        }
        baseActivityScanForBaseActivity.finish();
    }

    public void setLeftIcon(int i, int i2, int i3) {
        this.a.b.setBackground(getResources().getDrawable(i));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(o5f.dp2px(i2), o5f.dp2px(i3));
        layoutParams.leftMargin = o5f.dp2px(20.0f);
        this.a.b.setLayoutParams(layoutParams);
    }

    public void setTitle(@tkf int i, Context context) {
        setTitle(context.getResources().getString(i));
    }

    public void showBottomLine() {
        this.a.e.setVisibility(0);
    }

    public void showLeftIcon() {
        this.a.b.setVisibility(0);
        this.b = 0;
        this.a.d.setPadding(0, 0, this.c, 0);
    }

    public void setTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            this.a.d.setText("");
        } else {
            this.a.d.setText(str);
        }
    }

    public ToolBar(@kya Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.c = 0;
        init(context);
    }

    public ToolBar(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i) {
        super(context, attributeSet, i);
        this.b = 0;
        this.c = 0;
        init(context);
    }
}
