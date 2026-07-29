package com.eyevue.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.eyevue.common.R;
import defpackage.nrf;
import defpackage.vz8;

/* JADX INFO: loaded from: classes4.dex */
public class LoadingView extends FrameLayout implements View.OnClickListener {
    public final vz8 a;
    public a b;

    public interface a {
        void onRetry();
    }

    public LoadingView(Context context) {
        this(context, null);
    }

    private void setViewHide(View... views) {
        for (View view : views) {
            if (view.getVisibility() != 8) {
                view.setVisibility(8);
            }
        }
    }

    private void setViewShow(View... views) {
        for (View view : views) {
            if (view.getVisibility() != 0) {
                view.setVisibility(0);
            }
        }
    }

    public vz8 getBinding() {
        return this.a;
    }

    public void hide() {
        setVisibility(8);
    }

    public void hideAllView() {
        setViewHide(this);
    }

    @Override // android.view.View.OnClickListener
    @nrf({"NonConstantResourceId"})
    public void onClick(View v) {
        a aVar;
        if (v.getId() != R.id.tv_again || (aVar = this.b) == null) {
            return;
        }
        aVar.onRetry();
    }

    public void setLoadingViewCallBack(a callBack) {
        this.b = callBack;
    }

    public void showLoadingView() {
        vz8 vz8Var = this.a;
        setViewShow(this, vz8Var.b, vz8Var.e);
        vz8 vz8Var2 = this.a;
        setViewHide(vz8Var2.f, vz8Var2.m, vz8Var2.d);
    }

    public void showNoDataView() {
        setViewShow(this, this.a.f);
        vz8 vz8Var = this.a;
        setViewHide(vz8Var.b, vz8Var.e, vz8Var.m, vz8Var.d);
    }

    public void showNoNetView() {
        vz8 vz8Var = this.a;
        setViewShow(this, vz8Var.m, vz8Var.d);
        vz8 vz8Var2 = this.a;
        setViewHide(vz8Var2.b, vz8Var2.e, vz8Var2.f);
    }

    public LoadingView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public LoadingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        vz8 vz8VarInflate = vz8.inflate(LayoutInflater.from(context));
        this.a = vz8VarInflate;
        showLoadingView();
        vz8VarInflate.d.setOnClickListener(this);
        vz8VarInflate.d.setEnabled(true);
        addView(vz8VarInflate.getRoot());
    }
}
