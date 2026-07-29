package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class gc3 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final TextView b;

    private gc3(@kya LinearLayout rootView, @kya TextView tabText) {
        this.a = rootView;
        this.b = tabText;
    }

    @kya
    public static gc3 bind(@kya View rootView) {
        int i = R.id.tab_text;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            return new gc3((LinearLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static gc3 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static gc3 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.custom_dialog_tab, parent, false);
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
