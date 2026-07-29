package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ubc implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final ImageView c;

    @kya
    public final CheckBox d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    private ubc(@kya LinearLayout rootView, @kya LinearLayout imgCancel, @kya ImageView imgTransView, @kya CheckBox showCheckbox, @kya TextView textTip, @kya TextView txtTip) {
        this.a = rootView;
        this.b = imgCancel;
        this.c = imgTransView;
        this.d = showCheckbox;
        this.e = textTip;
        this.f = txtTip;
    }

    @kya
    public static ubc bind(@kya View rootView) {
        int i = R.id.img_cancel;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.img_trans_view;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.show_checkbox;
                CheckBox checkBox = (CheckBox) sfh.findChildViewById(rootView, i);
                if (checkBox != null) {
                    i = R.id.text_tip;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.txt_tip;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            return new ubc((LinearLayout) rootView, linearLayout, imageView, checkBox, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static ubc inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ubc inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.phone_ear_show_tip, parent, false);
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
