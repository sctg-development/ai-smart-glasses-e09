package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class y34 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final View L;

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final View e;

    @kya
    public final TextView f;

    @kya
    public final LinearLayout m;

    private y34(@kya LinearLayout rootView, @kya LinearLayout dialogClearTextBottomLayout, @kya LinearLayout dialogClearTextContainerLayout, @kya LinearLayout dialogClearTextEditLayout, @kya View dialogClearTextHorizontalDivide, @kya TextView dialogClearTextLeftTv, @kya LinearLayout dialogClearTextMainLayout, @kya TextView dialogClearTextRightTv, @kya TextView dialogClearTextTipTv, @kya TextView dialogClearTextTitleTv, @kya View dialogClearTextVerticalDivide) {
        this.a = rootView;
        this.b = dialogClearTextBottomLayout;
        this.c = dialogClearTextContainerLayout;
        this.d = dialogClearTextEditLayout;
        this.e = dialogClearTextHorizontalDivide;
        this.f = dialogClearTextLeftTv;
        this.m = dialogClearTextMainLayout;
        this.C = dialogClearTextRightTv;
        this.F = dialogClearTextTipTv;
        this.H = dialogClearTextTitleTv;
        this.L = dialogClearTextVerticalDivide;
    }

    @kya
    public static y34 bind(@kya View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.dialog_clear_text_bottom_layout;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.dialog_clear_text_container_layout;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.dialog_clear_text_edit_layout;
                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout3 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.dialog_clear_text_horizontal_divide))) != null) {
                    i = R.id.dialog_clear_text_left_tv;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.dialog_clear_text_main_layout;
                        LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                        if (linearLayout4 != null) {
                            i = R.id.dialog_clear_text_right_tv;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.dialog_clear_text_tip_tv;
                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.dialog_clear_text_title_tv;
                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView4 != null && (viewFindChildViewById2 = sfh.findChildViewById(rootView, (i = R.id.dialog_clear_text_vertical_divide))) != null) {
                                        return new y34((LinearLayout) rootView, linearLayout, linearLayout2, linearLayout3, viewFindChildViewById, textView, linearLayout4, textView2, textView3, textView4, viewFindChildViewById2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static y34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static y34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_go_setting_connect_tip, parent, false);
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
