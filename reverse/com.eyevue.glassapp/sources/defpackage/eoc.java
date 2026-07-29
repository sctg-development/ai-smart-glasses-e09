package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class eoc implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final Button b;

    @kya
    public final Button c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    private eoc(@kya LinearLayout rootView, @kya Button btnAgree, @kya Button btnDisagree, @kya TextView tvPrivacyContent, @kya TextView tvPrivacyTip) {
        this.a = rootView;
        this.b = btnAgree;
        this.c = btnDisagree;
        this.d = tvPrivacyContent;
        this.e = tvPrivacyTip;
    }

    @kya
    public static eoc bind(@kya View rootView) {
        int i = R.id.btn_agree;
        Button button = (Button) sfh.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.btn_disagree;
            Button button2 = (Button) sfh.findChildViewById(rootView, i);
            if (button2 != null) {
                i = R.id.tv_privacy_content;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_privacy_tip;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new eoc((LinearLayout) rootView, button, button2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static eoc inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static eoc inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.ppw_privacy, parent, false);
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
