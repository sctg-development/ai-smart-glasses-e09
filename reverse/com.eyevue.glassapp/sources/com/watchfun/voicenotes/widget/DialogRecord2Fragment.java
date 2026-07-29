package com.watchfun.voicenotes.widget;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.watchfun.base.BaseDialogFragment;
import defpackage.kya;
import defpackage.l1b;
import defpackage.s44;
import defpackage.ulb;

/* JADX INFO: loaded from: classes6.dex */
public class DialogRecord2Fragment extends BaseDialogFragment {
    public ulb c;
    public s44 d;
    public String e;
    public String f;
    public String m;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecord2Fragment.this.dismiss();
            if (DialogRecord2Fragment.this.c != null) {
                DialogRecord2Fragment.this.c.onKeyEvent(0);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecord2Fragment.this.dismiss();
            if (DialogRecord2Fragment.this.c != null) {
                DialogRecord2Fragment.this.c.onKeyEvent(1);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@l1b Bundle bundle) {
        super.onActivityCreated(bundle);
        this.d.d.setOnClickListener(new a());
        this.d.f.setOnClickListener(new b());
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        Window window;
        this.d = s44.inflate(layoutInflater, viewGroup, false);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        if (!TextUtils.isEmpty(this.e)) {
            this.d.e.setText(this.e);
        }
        if (!TextUtils.isEmpty(this.f)) {
            this.d.d.setText(this.f);
        }
        if (!TextUtils.isEmpty(this.m)) {
            this.d.f.setText(this.m);
        }
        return this.d.getRoot();
    }

    public void setLeftText(String str) {
        this.f = str;
    }

    public void setOnEventDialog(ulb ulbVar) {
        this.c = ulbVar;
    }

    public void setRightText(String str) {
        this.m = str;
    }

    public void setTitle(String str) {
        this.e = str;
    }
}
