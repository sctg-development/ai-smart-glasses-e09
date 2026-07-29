package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class cjh implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    private cjh(@kya ConstraintLayout rootView, @kya TextView tvTopbarLeft, @kya TextView tvTopbarRight, @kya TextView tvTopbarTitle) {
        this.a = rootView;
        this.b = tvTopbarLeft;
        this.c = tvTopbarRight;
        this.d = tvTopbarTitle;
    }

    @kya
    public static cjh bind(@kya View rootView) {
        int i = R.id.tv_topbar_left;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tv_topbar_right;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tv_topbar_title;
                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView3 != null) {
                    return new cjh((ConstraintLayout) rootView, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static cjh inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static cjh inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_topbar, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
