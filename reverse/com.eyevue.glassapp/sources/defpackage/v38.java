package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class v38 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final RelativeLayout b;

    @kya
    public final ImageView c;

    @kya
    public final RelativeLayout d;

    @kya
    public final TextView e;

    private v38(@kya RelativeLayout rootView, @kya RelativeLayout itemOne, @kya ImageView ivSelect, @kya RelativeLayout rootLayout, @kya TextView transValue) {
        this.a = rootView;
        this.b = itemOne;
        this.c = ivSelect;
        this.d = rootLayout;
        this.e = transValue;
    }

    @kya
    public static v38 bind(@kya View rootView) {
        int i = R.id.item_one;
        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
        if (relativeLayout != null) {
            i = R.id.iv_select;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                RelativeLayout relativeLayout2 = (RelativeLayout) rootView;
                i = R.id.trans_value;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    return new v38(relativeLayout2, relativeLayout, imageView, relativeLayout2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static v38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static v38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_real_time_trans, parent, false);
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
