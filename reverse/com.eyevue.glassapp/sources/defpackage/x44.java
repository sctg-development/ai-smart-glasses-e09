package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class x44 implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final View b;

    @kya
    public final LinearLayout c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    private x44(@kya FrameLayout rootView, @kya View dialogClearTextVerticalDivide, @kya LinearLayout dialogTextBottomLayout, @kya TextView tvCancel, @kya TextView tvSure) {
        this.a = rootView;
        this.b = dialogClearTextVerticalDivide;
        this.c = dialogTextBottomLayout;
        this.d = tvCancel;
        this.e = tvSure;
    }

    @kya
    public static x44 bind(@kya View rootView) {
        int i = R.id.dialog_clear_text_vertical_divide;
        View viewFindChildViewById = sfh.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            i = R.id.dialog_text_bottom_layout;
            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.tv_cancel;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_sure;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new x44((FrameLayout) rootView, viewFindChildViewById, linearLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static x44 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static x44 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_record_layout, parent, false);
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
