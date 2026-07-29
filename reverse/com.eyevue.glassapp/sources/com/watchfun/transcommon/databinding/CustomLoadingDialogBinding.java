package com.watchfun.transcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.watchfun.transcommon.R;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qfh;

/* JADX INFO: loaded from: classes6.dex */
public final class CustomLoadingDialogBinding implements qfh {

    @kya
    private final LinearLayout rootView;

    private CustomLoadingDialogBinding(@kya LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    @kya
    public static CustomLoadingDialogBinding bind(@kya View view) {
        if (view != null) {
            return new CustomLoadingDialogBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @kya
    public static CustomLoadingDialogBinding inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static CustomLoadingDialogBinding inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_loading_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
