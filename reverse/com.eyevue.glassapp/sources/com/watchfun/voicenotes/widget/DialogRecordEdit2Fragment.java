package com.watchfun.voicenotes.widget;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.watchfun.base.BaseDialogFragment;
import com.watchfun.voicenotes.CommonWebViewActivity;
import defpackage.e9h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.w34;
import defpackage.wlb;

/* JADX INFO: loaded from: classes6.dex */
public class DialogRecordEdit2Fragment extends BaseDialogFragment {
    public wlb c;
    public w34 d;
    public String e;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordEdit2Fragment.this.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordEdit2Fragment.this.dismiss();
            if (DialogRecordEdit2Fragment.this.c != null) {
                DialogRecordEdit2Fragment.this.c.onInput(DialogRecordEdit2Fragment.this.d.b.getText().toString());
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordEdit2Fragment.this.d.b.setText("");
        }
    }

    public static DialogRecordEdit2Fragment getInstance(String str) {
        DialogRecordEdit2Fragment dialogRecordEdit2Fragment = new DialogRecordEdit2Fragment();
        Bundle bundle = new Bundle();
        bundle.putString(CommonWebViewActivity.N, str);
        dialogRecordEdit2Fragment.setArguments(bundle);
        return dialogRecordEdit2Fragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@l1b Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!TextUtils.isEmpty(this.e)) {
            this.d.f.setText(this.e);
        }
        this.d.b.setText(getArguments().getString(CommonWebViewActivity.N));
        w34 w34Var = this.d;
        e9h.setupTextWatcher(w34Var.b, w34Var.e);
        this.d.d.setOnClickListener(new a());
        this.d.e.setOnClickListener(new b());
        this.d.c.setOnClickListener(new c());
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        w34 w34VarInflate = w34.inflate(layoutInflater, viewGroup, false);
        this.d = w34VarInflate;
        return w34VarInflate.getRoot();
    }

    public void setOnEventEditDialog(wlb wlbVar) {
        this.c = wlbVar;
    }

    public void setTitleTip(String str) {
        this.e = str;
    }
}
