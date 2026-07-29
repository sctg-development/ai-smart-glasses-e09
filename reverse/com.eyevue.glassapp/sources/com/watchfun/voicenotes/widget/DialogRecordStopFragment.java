package com.watchfun.voicenotes.widget;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.watchfun.base.BaseDialogFragment;
import defpackage.f54;
import defpackage.kya;
import defpackage.l1b;
import defpackage.ulb;

/* JADX INFO: loaded from: classes6.dex */
public class DialogRecordStopFragment extends BaseDialogFragment {
    public f54 c;
    public ulb d;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordStopFragment.this.dismiss();
            if (DialogRecordStopFragment.this.d != null) {
                DialogRecordStopFragment.this.d.onKeyEvent(0);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogRecordStopFragment.this.dismiss();
            if (DialogRecordStopFragment.this.d != null) {
                DialogRecordStopFragment.this.d.onKeyEvent(1);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@l1b Bundle bundle) {
        super.onActivityCreated(bundle);
        this.c.d.setOnClickListener(new a());
        this.c.e.setOnClickListener(new b());
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        f54 f54VarInflate = f54.inflate(layoutInflater, viewGroup, false);
        this.c = f54VarInflate;
        return f54VarInflate.getRoot();
    }

    public void setOnEventDialog(ulb ulbVar) {
        this.d = ulbVar;
    }
}
