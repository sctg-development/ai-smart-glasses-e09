package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ga4 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final View F;

    @kya
    public final View H;

    @kya
    public final LinearLayout L;

    @kya
    public final ProgressBar M;

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final RelativeLayout c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final LinearLayout f;

    @kya
    public final TextView m;

    private ga4(@kya LinearLayout rootView, @kya LinearLayout contentParent, @kya RelativeLayout dialogContentContainer, @kya TextView dialogLeftBtn, @kya TextView dialogMessage, @kya LinearLayout dialogNotifyLl, @kya TextView dialogRightBtn, @kya TextView dialogTitle, @kya View dividerId, @kya View lineId, @kya LinearLayout llDialogContainer, @kya ProgressBar progressBar) {
        this.a = rootView;
        this.b = contentParent;
        this.c = dialogContentContainer;
        this.d = dialogLeftBtn;
        this.e = dialogMessage;
        this.f = dialogNotifyLl;
        this.m = dialogRightBtn;
        this.C = dialogTitle;
        this.F = dividerId;
        this.H = lineId;
        this.L = llDialogContainer;
        this.M = progressBar;
    }

    @kya
    public static ga4 bind(@kya View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.content_parent;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.dialog_content_container;
            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.dialog_left_btn;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.dialog_message;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.dialog_notify_ll;
                        LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                        if (linearLayout2 != null) {
                            i = R.id.dialog_right_btn;
                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.dialog_title;
                                TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView4 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.divider_id))) != null && (viewFindChildViewById2 = sfh.findChildViewById(rootView, (i = R.id.line_id))) != null) {
                                    i = R.id.ll_dialog_container;
                                    LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.progressBar;
                                        ProgressBar progressBar = (ProgressBar) sfh.findChildViewById(rootView, i);
                                        if (progressBar != null) {
                                            return new ga4((LinearLayout) rootView, linearLayout, relativeLayout, textView, textView2, linearLayout2, textView3, textView4, viewFindChildViewById, viewFindChildViewById2, linearLayout3, progressBar);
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
    public static ga4 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ga4 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dlg_easy_dialog, parent, false);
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
