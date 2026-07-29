package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ghf implements qfh {

    @kya
    public final View a;

    @kya
    public final View b;

    private ghf(@kya View rootView, @kya View statusBarHeight) {
        this.a = rootView;
        this.b = statusBarHeight;
    }

    @kya
    public static ghf bind(@kya View rootView) {
        if (rootView != null) {
            return new ghf(rootView, rootView);
        }
        throw new NullPointerException("rootView");
    }

    @kya
    public static ghf inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @Override // defpackage.qfh
    @kya
    public View getRoot() {
        return this.a;
    }

    @kya
    public static ghf inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.status_bar_view, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
