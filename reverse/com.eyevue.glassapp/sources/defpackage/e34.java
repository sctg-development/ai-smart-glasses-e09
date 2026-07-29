package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class e34 implements qfh {

    @kya
    public final View C;

    @kya
    public final LinearLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final LinearLayout d;

    @kya
    public final LinearLayout e;

    @kya
    public final LinearLayout f;

    @kya
    public final TextView m;

    private e34(@kya LinearLayout rootView, @kya TextView btnCancel, @kya TextView btnDelete, @kya LinearLayout dialogClearTextBottomLayout, @kya LinearLayout dialogClearTextContainerLayout, @kya LinearLayout dialogClearTextMainLayout, @kya TextView dialogClearTextTitleTv, @kya View dialogClearTextVerticalDivide) {
        this.a = rootView;
        this.b = btnCancel;
        this.c = btnDelete;
        this.d = dialogClearTextBottomLayout;
        this.e = dialogClearTextContainerLayout;
        this.f = dialogClearTextMainLayout;
        this.m = dialogClearTextTitleTv;
        this.C = dialogClearTextVerticalDivide;
    }

    @kya
    public static e34 bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.btn_cancel;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.btn_delete;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.dialog_clear_text_bottom_layout;
                LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.dialog_clear_text_container_layout;
                    LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout2 != null) {
                        i = R.id.dialog_clear_text_main_layout;
                        LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                        if (linearLayout3 != null) {
                            i = R.id.dialog_clear_text_title_tv;
                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView3 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.dialog_clear_text_vertical_divide))) != null) {
                                return new e34((LinearLayout) rootView, textView, textView2, linearLayout, linearLayout2, linearLayout3, textView3, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static e34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static e34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_alarm_delete, parent, false);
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
