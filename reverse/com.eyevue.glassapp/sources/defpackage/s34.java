package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class s34 implements qfh {

    @kya
    public final ProgressBar C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final RelativeLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final View e;

    @kya
    public final View f;

    @kya
    public final LinearLayout m;

    private s34(@kya LinearLayout rootView, @kya LinearLayout contentParent, @kya RelativeLayout dialogContentContainer, @kya LinearLayout dialogNotifyLl, @kya View dividerId, @kya View lineId, @kya LinearLayout llDialogContainer, @kya ProgressBar progressBar, @kya TextView tvContent, @kya TextView tvLeft, @kya TextView tvRight, @kya TextView tvTitle) {
        this.a = rootView;
        this.b = contentParent;
        this.c = dialogContentContainer;
        this.d = dialogNotifyLl;
        this.e = dividerId;
        this.f = lineId;
        this.m = llDialogContainer;
        this.C = progressBar;
        this.F = tvContent;
        this.H = tvLeft;
        this.L = tvRight;
        this.M = tvTitle;
    }

    @kya
    public static s34 bind(@kya View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.content_parent;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.dialog_content_container;
            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.dialog_notify_ll;
                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout2 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.divider_id))) != null && (viewFindChildViewById2 = sfh.findChildViewById(rootView, (i = R.id.line_id))) != null) {
                    i = R.id.ll_dialog_container;
                    LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout3 != null) {
                        i = R.id.progressBar;
                        ProgressBar progressBar = (ProgressBar) sfh.findChildViewById(rootView, i);
                        if (progressBar != null) {
                            i = R.id.tv_content;
                            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tv_left;
                                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tv_right;
                                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tv_title;
                                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            return new s34((LinearLayout) rootView, linearLayout, relativeLayout, linearLayout2, viewFindChildViewById, viewFindChildViewById2, linearLayout3, progressBar, textView, textView2, textView3, textView4);
                                        }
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
    public static s34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static s34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_container, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
