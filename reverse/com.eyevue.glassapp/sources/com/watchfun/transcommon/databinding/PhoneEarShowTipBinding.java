package com.watchfun.transcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.transcommon.R;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qfh;

/* JADX INFO: loaded from: classes6.dex */
public final class PhoneEarShowTipBinding implements qfh {

    @kya
    public final LinearLayout imgCancel;

    @kya
    public final ImageView imgTransView;

    @kya
    private final LinearLayout rootView;

    @kya
    public final CheckBox showCheckbox;

    @kya
    public final TextView textTip;

    @kya
    public final TextView txtTip;

    private PhoneEarShowTipBinding(@kya LinearLayout linearLayout, @kya LinearLayout linearLayout2, @kya ImageView imageView, @kya CheckBox checkBox, @kya TextView textView, @kya TextView textView2) {
        this.rootView = linearLayout;
        this.imgCancel = linearLayout2;
        this.imgTransView = imageView;
        this.showCheckbox = checkBox;
        this.textTip = textView;
        this.txtTip = textView2;
    }

    @kya
    public static PhoneEarShowTipBinding bind(@kya View view) {
        int i = R.id.img_cancel;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R.id.img_trans_view;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R.id.show_checkbox;
                CheckBox checkBox = (CheckBox) view.findViewById(i);
                if (checkBox != null) {
                    i = R.id.text_tip;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        i = R.id.txt_tip;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            return new PhoneEarShowTipBinding((LinearLayout) view, linearLayout, imageView, checkBox, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static PhoneEarShowTipBinding inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static PhoneEarShowTipBinding inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.phone_ear_show_tip, viewGroup, false);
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
