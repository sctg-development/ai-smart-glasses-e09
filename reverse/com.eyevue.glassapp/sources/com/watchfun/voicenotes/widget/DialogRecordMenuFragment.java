package com.watchfun.voicenotes.widget;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.watchfun.base.BaseDialogFragment;
import defpackage.g44;
import defpackage.kya;
import defpackage.l1b;
import defpackage.ulb;

/* JADX INFO: loaded from: classes6.dex */
public class DialogRecordMenuFragment extends BaseDialogFragment {
    public ulb c;
    public g44 d;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordMenuFragment.this.dismiss();
            if (DialogRecordMenuFragment.this.c != null) {
                DialogRecordMenuFragment.this.c.onKeyEvent(0);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordMenuFragment.this.dismiss();
            if (DialogRecordMenuFragment.this.c != null) {
                DialogRecordMenuFragment.this.c.onKeyEvent(1);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordMenuFragment.this.dismiss();
            if (DialogRecordMenuFragment.this.c != null) {
                DialogRecordMenuFragment.this.c.onKeyEvent(2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@l1b Bundle bundle) {
        super.onActivityCreated(bundle);
        this.d.b.setOnClickListener(new a());
        this.d.c.setOnClickListener(new b());
        this.d.d.setOnClickListener(new c());
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        g44 g44VarInflate = g44.inflate(layoutInflater, viewGroup, false);
        this.d = g44VarInflate;
        return g44VarInflate.getRoot();
    }

    public void setOnEventDialog(ulb ulbVar) {
        this.c = ulbVar;
    }
}
