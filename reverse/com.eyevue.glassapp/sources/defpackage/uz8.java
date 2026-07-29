package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class uz8 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ProgressBar b;

    @kya
    public final RelativeLayout c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private uz8(@kya RelativeLayout rootView, @kya ProgressBar progressbarLoading, @kya RelativeLayout rlRootView, @kya TextView tvAgain, @kya TextView tvLoadingHint, @kya TextView tvNoDataHint, @kya TextView tvNoNetHint) {
        this.a = rootView;
        this.b = progressbarLoading;
        this.c = rlRootView;
        this.d = tvAgain;
        this.e = tvLoadingHint;
        this.f = tvNoDataHint;
        this.m = tvNoNetHint;
    }

    @kya
    public static uz8 bind(@kya View rootView) {
        int i = R.id.progressbar_loading;
        ProgressBar progressBar = (ProgressBar) sfh.findChildViewById(rootView, i);
        if (progressBar != null) {
            RelativeLayout relativeLayout = (RelativeLayout) rootView;
            i = R.id.tv_again;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_loading_hint;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv_no_data_hint;
                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tv_no_net_hint;
                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            return new uz8(relativeLayout, progressBar, relativeLayout, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static uz8 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static uz8 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.loading_view_layout, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
