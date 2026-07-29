package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class v44 implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final TextView b;

    private v44(@kya FrameLayout rootView, @kya TextView tvSure) {
        this.a = rootView;
        this.b = tvSure;
    }

    @kya
    public static v44 bind(@kya View rootView) {
        int i = R.id.tv_sure;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            return new v44((FrameLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static v44 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static v44 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_record_hint_layout, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public FrameLayout getRoot() {
        return this.a;
    }
}
