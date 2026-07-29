package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class mkg implements qfh {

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

    private mkg(@kya RelativeLayout rootView, @kya RelativeLayout itemOne, @kya ImageView ivSelect, @kya RelativeLayout rootLayout, @kya TextView transValue) {
        this.a = rootView;
        this.b = itemOne;
        this.c = ivSelect;
        this.d = rootLayout;
        this.e = transValue;
    }

    @kya
    public static mkg bind(@kya View rootView) {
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
                    return new mkg(relativeLayout2, relativeLayout, imageView, relativeLayout2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static mkg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static mkg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_machine_item_public, parent, false);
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
