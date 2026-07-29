package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ye5 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    private ye5(@kya RelativeLayout rootView, @kya TextView title) {
        this.a = rootView;
        this.b = title;
    }

    @kya
    public static ye5 bind(@kya View rootView) {
        int i = R.id.title;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            return new ye5((RelativeLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static ye5 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ye5 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.feedback_select_list_item, parent, false);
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
