package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class f44 implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    private f44(@kya FrameLayout rootView, @kya TextView tvCancel, @kya TextView tvDelete, @kya TextView tvEdit) {
        this.a = rootView;
        this.b = tvCancel;
        this.c = tvDelete;
        this.d = tvEdit;
    }

    @kya
    public static f44 bind(@kya View rootView) {
        int i = R.id.tvCancel;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tv_delete;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tv_edit;
                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView3 != null) {
                    return new f44((FrameLayout) rootView, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static f44 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static f44 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_main_menu, parent, false);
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
