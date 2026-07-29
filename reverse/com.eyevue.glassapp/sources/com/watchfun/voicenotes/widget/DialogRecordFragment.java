package com.watchfun.voicenotes.widget;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.watchfun.base.BaseDialogFragment;
import defpackage.kya;
import defpackage.l1b;
import defpackage.ulb;
import defpackage.w44;

/* JADX INFO: loaded from: classes6.dex */
public class DialogRecordFragment extends BaseDialogFragment {
    public ulb c;
    public w44 d;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordFragment.this.dismiss();
            if (DialogRecordFragment.this.c != null) {
                DialogRecordFragment.this.c.onKeyEvent(0);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordFragment.this.dismiss();
            if (DialogRecordFragment.this.c != null) {
                DialogRecordFragment.this.c.onKeyEvent(1);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@l1b Bundle bundle) {
        super.onActivityCreated(bundle);
        this.d.d.setOnClickListener(new a());
        this.d.e.setOnClickListener(new b());
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        w44 w44VarInflate = w44.inflate(layoutInflater, viewGroup, false);
        this.d = w44VarInflate;
        return w44VarInflate.getRoot();
    }

    public void setOnEventDialog(ulb ulbVar) {
        this.c = ulbVar;
    }
}
