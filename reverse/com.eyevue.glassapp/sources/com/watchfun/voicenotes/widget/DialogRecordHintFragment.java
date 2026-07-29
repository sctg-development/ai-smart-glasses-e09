package com.watchfun.voicenotes.widget;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.watchfun.base.BaseDialogFragment;
import defpackage.kya;
import defpackage.l1b;
import defpackage.u44;
import defpackage.ulb;

/* JADX INFO: loaded from: classes6.dex */
public class DialogRecordHintFragment extends BaseDialogFragment {
    public ulb c;
    public u44 d;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordHintFragment.this.dismiss();
            if (DialogRecordHintFragment.this.c != null) {
                DialogRecordHintFragment.this.c.onKeyEvent(1);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@l1b Bundle bundle) {
        super.onActivityCreated(bundle);
        this.d.b.setOnClickListener(new a());
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        u44 u44VarInflate = u44.inflate(layoutInflater, viewGroup, false);
        this.d = u44VarInflate;
        return u44VarInflate.getRoot();
    }

    public void setOnEventDialog(ulb ulbVar) {
        this.c = ulbVar;
    }
}
