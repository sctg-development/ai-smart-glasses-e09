package com.watchfun.transcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.transcommon.R;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qfh;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityAiSelectTarnsBinding implements qfh {

    @kya
    public final ImageView ivBack;

    @kya
    private final LinearLayout rootView;

    @kya
    public final EditText searchEdit;

    @kya
    public final RecyclerView selectTransRc;

    @kya
    public final RelativeLayout title;

    @kya
    public final TextView tvNum;

    @kya
    public final TextView tvTitle;

    private ActivityAiSelectTarnsBinding(@kya LinearLayout linearLayout, @kya ImageView imageView, @kya EditText editText, @kya RecyclerView recyclerView, @kya RelativeLayout relativeLayout, @kya TextView textView, @kya TextView textView2) {
        this.rootView = linearLayout;
        this.ivBack = imageView;
        this.searchEdit = editText;
        this.selectTransRc = recyclerView;
        this.title = relativeLayout;
        this.tvNum = textView;
        this.tvTitle = textView2;
    }

    @kya
    public static ActivityAiSelectTarnsBinding bind(@kya View view) {
        int i = R.id.iv_back;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R.id.search_edit;
            EditText editText = (EditText) view.findViewById(i);
            if (editText != null) {
                i = R.id.select_trans_rc;
                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                if (recyclerView != null) {
                    i = R.id.title;
                    RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                    if (relativeLayout != null) {
                        i = R.id.tv_num;
                        TextView textView = (TextView) view.findViewById(i);
                        if (textView != null) {
                            i = R.id.tv_title;
                            TextView textView2 = (TextView) view.findViewById(i);
                            if (textView2 != null) {
                                return new ActivityAiSelectTarnsBinding((LinearLayout) view, imageView, editText, recyclerView, relativeLayout, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static ActivityAiSelectTarnsBinding inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static ActivityAiSelectTarnsBinding inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_ai_select_tarns, viewGroup, false);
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
