package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class m44 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final Button b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    private m44(@kya LinearLayout rootView, @kya Button btnAgree, @kya TextView tvTip, @kya TextView tvTipContent) {
        this.a = rootView;
        this.b = btnAgree;
        this.c = tvTip;
        this.d = tvTipContent;
    }

    @kya
    public static m44 bind(@kya View rootView) {
        int i = R.id.btn_agree;
        Button button = (Button) sfh.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.tv_tip;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_tip_content;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new m44((LinearLayout) rootView, button, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static m44 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static m44 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_ota_tip, parent, false);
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
