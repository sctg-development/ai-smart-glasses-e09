package com.watchfun.voicenotes.widget;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.watchfun.base.BaseDialogFragment;
import com.watchfun.voicenotes.CommonWebViewActivity;
import defpackage.kya;
import defpackage.l1b;
import defpackage.o34;
import defpackage.wlb;

/* JADX INFO: loaded from: classes6.dex */
public class DialogRecordEditNewFragment extends BaseDialogFragment {
    public wlb c;
    public o34 d;
    public String e;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordEditNewFragment.this.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordEditNewFragment.this.dismiss();
            if (DialogRecordEditNewFragment.this.c != null) {
                DialogRecordEditNewFragment.this.c.onInput(DialogRecordEditNewFragment.this.d.b.getText().toString());
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordEditNewFragment.this.d.b.setText("");
        }
    }

    public static DialogRecordEditNewFragment getInstance(String str) {
        DialogRecordEditNewFragment dialogRecordEditNewFragment = new DialogRecordEditNewFragment();
        Bundle bundle = new Bundle();
        bundle.putString(CommonWebViewActivity.N, str);
        dialogRecordEditNewFragment.setArguments(bundle);
        return dialogRecordEditNewFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@l1b Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!TextUtils.isEmpty(this.e)) {
            this.d.f.setText(this.e);
        }
        this.d.b.setText(getArguments().getString(CommonWebViewActivity.N));
        this.d.d.setOnClickListener(new a());
        this.d.e.setOnClickListener(new b());
        this.d.c.setOnClickListener(new c());
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        o34 o34VarInflate = o34.inflate(layoutInflater, viewGroup, false);
        this.d = o34VarInflate;
        return o34VarInflate.getRoot();
    }

    public void setOnEventEditDialog(wlb wlbVar) {
        this.c = wlbVar;
    }

    public void setTitleTip(String str) {
        this.e = str;
    }
}
