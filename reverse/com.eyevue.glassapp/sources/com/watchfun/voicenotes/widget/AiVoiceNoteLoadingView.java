package com.watchfun.voicenotes.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.watchfun.voicenotes.R;
import defpackage.il;
import defpackage.nrf;

/* JADX INFO: loaded from: classes6.dex */
public class AiVoiceNoteLoadingView extends FrameLayout implements View.OnClickListener {
    public final il a;
    public a b;

    public interface a {
        void onRetry();
    }

    public AiVoiceNoteLoadingView(Context context) {
        this(context, null);
    }

    private void setViewHide(View... viewArr) {
        for (View view : viewArr) {
            if (view.getVisibility() != 8) {
                view.setVisibility(8);
            }
        }
    }

    private void setViewShow(View... viewArr) {
        for (View view : viewArr) {
            if (view.getVisibility() != 0) {
                view.setVisibility(0);
            }
        }
    }

    public il getBinding() {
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
    public void onClick(View view) {
        a aVar;
        if (view.getId() != R.id.tv_again || (aVar = this.b) == null) {
            return;
        }
        aVar.onRetry();
    }

    public void setLoadingViewCallBack(a aVar) {
        this.b = aVar;
    }

    public void showLoadingView() {
        il ilVar = this.a;
        setViewShow(this, ilVar.b, ilVar.e);
        il ilVar2 = this.a;
        setViewHide(ilVar2.f, ilVar2.m, ilVar2.d);
    }

    public void showNoDataView() {
        setViewShow(this, this.a.f);
        il ilVar = this.a;
        setViewHide(ilVar.b, ilVar.e, ilVar.m, ilVar.d);
    }

    public void showNoNetView() {
        il ilVar = this.a;
        setViewShow(this, ilVar.m, ilVar.d);
        il ilVar2 = this.a;
        setViewHide(ilVar2.b, ilVar2.e, ilVar2.f);
    }

    public AiVoiceNoteLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AiVoiceNoteLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        il ilVarInflate = il.inflate(LayoutInflater.from(context));
        this.a = ilVarInflate;
        showLoadingView();
        ilVarInflate.d.setOnClickListener(this);
        ilVarInflate.d.setEnabled(true);
        addView(ilVarInflate.getRoot());
    }
}
