package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class w9 implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final TextView b;

    @kya
    public final ImageView c;

    @kya
    public final ConstraintLayout d;

    @kya
    public final LinearLayout e;

    @kya
    public final ToolBar f;

    @kya
    public final TextView m;

    private w9(@kya ConstraintLayout rootView, @kya TextView btnResearch, @kya ImageView ivImg, @kya ConstraintLayout llLayoutNoFind, @kya LinearLayout llLayoutSearch, @kya ToolBar toolbar, @kya TextView tvNoFind) {
        this.a = rootView;
        this.b = btnResearch;
        this.c = ivImg;
        this.d = llLayoutNoFind;
        this.e = llLayoutSearch;
        this.f = toolbar;
        this.m = tvNoFind;
    }

    @kya
    public static w9 bind(@kya View rootView) {
        int i = R.id.btn_research;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.iv_img;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.ll_layout_no_find;
                ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                if (constraintLayout != null) {
                    i = R.id.ll_layout_search;
                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.toolbar;
                        ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                        if (toolBar != null) {
                            i = R.id.tv_no_find;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                return new w9((ConstraintLayout) rootView, textView, imageView, constraintLayout, linearLayout, toolBar, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static w9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static w9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_add_device, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
