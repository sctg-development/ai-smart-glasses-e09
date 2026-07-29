package com.watchfun.translatewebsocket.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.translatewebsocket.R;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qfh;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityMainBinding implements qfh {

    @kya
    private final LinearLayout rootView;

    @kya
    public final TextView tvResult;

    @kya
    public final TextView tvStart;

    @kya
    public final TextView tvStop;

    private ActivityMainBinding(@kya LinearLayout linearLayout, @kya TextView textView, @kya TextView textView2, @kya TextView textView3) {
        this.rootView = linearLayout;
        this.tvResult = textView;
        this.tvStart = textView2;
        this.tvStop = textView3;
    }

    @kya
    public static ActivityMainBinding bind(@kya View view) {
        int i = R.id.tv_result;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R.id.tv_start;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                i = R.id.tv_stop;
                TextView textView3 = (TextView) view.findViewById(i);
                if (textView3 != null) {
                    return new ActivityMainBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static ActivityMainBinding inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static ActivityMainBinding inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_main, viewGroup, false);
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
