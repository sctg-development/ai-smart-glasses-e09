package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ua implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    @kya
    public final ToolBar e;

    @kya
    public final TextView f;

    private ua(@kya LinearLayout rootView, @kya TextView logOff, @kya TextView logOut, @kya TextView privacyAgreement, @kya ToolBar titleBar, @kya TextView tvUserAgreement) {
        this.a = rootView;
        this.b = logOff;
        this.c = logOut;
        this.d = privacyAgreement;
        this.e = titleBar;
        this.f = tvUserAgreement;
    }

    @kya
    public static ua bind(@kya View rootView) {
        int i = R.id.log_off;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.log_out;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.privacy_agreement;
                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.title_bar;
                    ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                    if (toolBar != null) {
                        i = R.id.tv_user_agreement;
                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            return new ua((LinearLayout) rootView, textView, textView2, textView3, toolBar, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static ua inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ua inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_setting, parent, false);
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
