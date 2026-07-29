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
public final class ViewEditBinding implements qfh {

    @kya
    public final LinearLayout llCancel;

    @kya
    public final LinearLayout llDelete;

    @kya
    public final LinearLayout llEdit;

    @kya
    public final LinearLayout llSelect;

    @kya
    private final LinearLayout rootView;

    private ViewEditBinding(@kya LinearLayout linearLayout, @kya LinearLayout linearLayout2, @kya LinearLayout linearLayout3, @kya LinearLayout linearLayout4, @kya LinearLayout linearLayout5) {
        this.rootView = linearLayout;
        this.llCancel = linearLayout2;
        this.llDelete = linearLayout3;
        this.llEdit = linearLayout4;
        this.llSelect = linearLayout5;
    }

    @kya
    public static ViewEditBinding bind(@kya View view) {
        int i = R.id.ll_cancel;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R.id.ll_delete;
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
            if (linearLayout2 != null) {
                LinearLayout linearLayout3 = (LinearLayout) view;
                i = R.id.ll_select;
                LinearLayout linearLayout4 = (LinearLayout) view.findViewById(i);
                if (linearLayout4 != null) {
                    return new ViewEditBinding(linearLayout3, linearLayout, linearLayout2, linearLayout3, linearLayout4);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static ViewEditBinding inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static ViewEditBinding inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_edit, viewGroup, false);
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
