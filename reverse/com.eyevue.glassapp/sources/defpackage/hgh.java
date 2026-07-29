package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class hgh implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final LinearLayout e;

    private hgh(@kya LinearLayout rootView, @kya LinearLayout llCancel, @kya LinearLayout llDelete, @kya LinearLayout llEdit, @kya LinearLayout llSelect) {
        this.a = rootView;
        this.b = llCancel;
        this.c = llDelete;
        this.d = llEdit;
        this.e = llSelect;
    }

    @kya
    public static hgh bind(@kya View rootView) {
        int i = R.id.ll_cancel;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.ll_delete;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                LinearLayout linearLayout3 = (LinearLayout) rootView;
                i = R.id.ll_select;
                LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout4 != null) {
                    return new hgh(linearLayout3, linearLayout, linearLayout2, linearLayout3, linearLayout4);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static hgh inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static hgh inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_edit, parent, false);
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
