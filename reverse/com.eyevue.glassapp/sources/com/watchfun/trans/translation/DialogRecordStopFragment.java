package com.watchfun.trans.translation;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.watchfun.base.BaseDialogFragment;
import defpackage.e54;
import defpackage.kya;
import defpackage.l1b;
import defpackage.vlb;

/* JADX INFO: loaded from: classes6.dex */
public class DialogRecordStopFragment extends BaseDialogFragment {
    public e54 c;
    public vlb d;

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
    public void onActivityCreated(@l1b Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.c.d.setOnClickListener(new a());
        this.c.e.setOnClickListener(new b());
    }

    @Override // androidx.fragment.app.Fragment
    @l1b
    public View onCreateView(@kya LayoutInflater inflater, @l1b ViewGroup container, @l1b Bundle savedInstanceState) {
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        e54 e54VarInflate = e54.inflate(inflater, container, false);
        this.c = e54VarInflate;
        return e54VarInflate.getRoot();
    }

    public void setOnEventDialog(vlb onEventDialog) {
        this.d = onEventDialog;
    }
}
