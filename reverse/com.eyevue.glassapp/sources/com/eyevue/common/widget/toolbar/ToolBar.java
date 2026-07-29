package com.eyevue.common.widget.toolbar;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.eyevue.common.R;
import com.watchfun.base.BaseActivity;
import defpackage.f9h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nh8;
import defpackage.qb0;
import defpackage.qeg;
import defpackage.tkf;
import defpackage.y30;

/* JADX INFO: loaded from: classes4.dex */
public class ToolBar extends FrameLayout implements View.OnClickListener {
    public qeg a;
    public int b;
    public int c;

    public ToolBar(@kya Context context) {
        super(context);
        this.b = 0;
        this.c = 0;
        nh8.setLanguage(context);
        init(context);
    }

    private void init(Context context) {
        qeg qegVarInflate = qeg.inflate(LayoutInflater.from(context));
        this.a = qegVarInflate;
        addView(qegVarInflate.getRoot());
        this.a.b.setOnClickListener(this);
        showLeftIcon();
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
    public void onClick(View v) {
        BaseActivity baseActivityScanForBaseActivity;
        if (v.getId() != R.id.iv_back || (baseActivityScanForBaseActivity = y30.scanForBaseActivity(getContext())) == null) {
            return;
        }
        baseActivityScanForBaseActivity.finish();
    }

    public void setTitle(@tkf int titleResId, Context context) {
        setTitle(context.getResources().getString(titleResId));
    }

    public void showBottomLine() {
        this.a.e.setVisibility(0);
    }

    public void showLeftIcon() {
        this.a.b.setVisibility(0);
        this.b = 0;
        this.a.d.setPadding(0, 0, this.c, 0);
    }

    public void setTitle(String title) {
        if (TextUtils.isEmpty(title)) {
            this.a.d.setText("");
        } else {
            this.a.d.setText(title);
        }
    }

    public ToolBar(@kya Context context, @l1b AttributeSet attrs) {
        super(context, attrs);
        this.b = 0;
        this.c = 0;
        init(context);
    }

    public ToolBar(@kya Context context, @l1b AttributeSet attrs, @qb0 int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.b = 0;
        this.c = 0;
        init(context);
    }
}
