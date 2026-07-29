package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class e44 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final Button b;

    @kya
    public final Button c;

    @kya
    public final LinearLayout d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    private e44(@kya LinearLayout rootView, @kya Button btnAgree, @kya Button btnDisagree, @kya LinearLayout btnLayout, @kya TextView tvContent, @kya TextView tvTitleTip) {
        this.a = rootView;
        this.b = btnAgree;
        this.c = btnDisagree;
        this.d = btnLayout;
        this.e = tvContent;
        this.f = tvTitleTip;
    }

    @kya
    public static e44 bind(@kya View rootView) {
        int i = R.id.btn_agree;
        Button button = (Button) sfh.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.btn_disagree;
            Button button2 = (Button) sfh.findChildViewById(rootView, i);
            if (button2 != null) {
                i = R.id.btn_layout;
                LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.tv_content;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tv_title_tip;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            return new e44((LinearLayout) rootView, button, button2, linearLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static e44 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static e44 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_logout, parent, false);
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
