package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class gd implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    private gd(@kya RelativeLayout rootView, @kya TextView click) {
        this.a = rootView;
        this.b = click;
    }

    @kya
    public static gd bind(@kya View rootView) {
        int i = R.id.click;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            return new gd((RelativeLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static gd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static gd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_test, parent, false);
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
