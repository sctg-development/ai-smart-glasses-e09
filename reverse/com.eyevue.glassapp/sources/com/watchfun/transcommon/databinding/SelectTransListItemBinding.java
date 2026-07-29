package com.watchfun.transcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.watchfun.transcommon.R;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qfh;

/* JADX INFO: loaded from: classes6.dex */
public final class SelectTransListItemBinding implements qfh {

    @kya
    public final ImageView checkbox;

    @kya
    public final TextView defaultName;

    @kya
    private final ConstraintLayout rootView;

    @kya
    public final TextView title;

    private SelectTransListItemBinding(@kya ConstraintLayout constraintLayout, @kya ImageView imageView, @kya TextView textView, @kya TextView textView2) {
        this.rootView = constraintLayout;
        this.checkbox = imageView;
        this.defaultName = textView;
        this.title = textView2;
    }

    @kya
    public static SelectTransListItemBinding bind(@kya View view) {
        int i = R.id.checkbox;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R.id.default_name;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R.id.title;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    return new SelectTransListItemBinding((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static SelectTransListItemBinding inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static SelectTransListItemBinding inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.select_trans_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
