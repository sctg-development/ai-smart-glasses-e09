package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class rvd implements qfh {

    @kya
    public final TextView C;

    @kya
    public final TextView F;

    @kya
    public final ConstraintLayout a;

    @kya
    public final View b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private rvd(@kya ConstraintLayout rootView, @kya View divider, @kya LinearLayout llLeft, @kya LinearLayout llRight, @kya TextView tvName, @kya TextView tvProgress, @kya TextView tvRedownload, @kya TextView tvSize, @kya TextView tvStatus) {
        this.a = rootView;
        this.b = divider;
        this.c = llLeft;
        this.d = llRight;
        this.e = tvName;
        this.f = tvProgress;
        this.m = tvRedownload;
        this.C = tvSize;
        this.F = tvStatus;
    }

    @kya
    public static rvd bind(@kya View rootView) {
        int i = R.id.divider;
        View viewFindChildViewById = sfh.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            i = R.id.ll_left;
            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.ll_right;
                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.tv_name;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tv_progress;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.tv_redownload;
                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.tv_size;
                                TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    i = R.id.tv_status;
                                    TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView5 != null) {
                                        return new rvd((ConstraintLayout) rootView, viewFindChildViewById, linearLayout, linearLayout2, textView, textView2, textView3, textView4, textView5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static rvd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static rvd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.rv_language_download, parent, false);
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
