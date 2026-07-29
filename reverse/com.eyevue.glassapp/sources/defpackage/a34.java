package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class a34 implements qfh {

    @kya
    public final View C;

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final View c;

    @kya
    public final TextView d;

    @kya
    public final LinearLayout e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private a34(@kya LinearLayout rootView, @kya LinearLayout dialogClearTextBottomLayout, @kya View dialogClearTextHorizontalDivide, @kya TextView dialogClearTextLeftTv, @kya LinearLayout dialogClearTextMainLayout, @kya TextView dialogClearTextRightTv, @kya TextView dialogClearTextTipTv, @kya View dialogClearTextVerticalDivide) {
        this.a = rootView;
        this.b = dialogClearTextBottomLayout;
        this.c = dialogClearTextHorizontalDivide;
        this.d = dialogClearTextLeftTv;
        this.e = dialogClearTextMainLayout;
        this.f = dialogClearTextRightTv;
        this.m = dialogClearTextTipTv;
        this.C = dialogClearTextVerticalDivide;
    }

    @kya
    public static a34 bind(@kya View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.dialog_clear_text_bottom_layout;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.dialog_clear_text_horizontal_divide))) != null) {
            i = R.id.dialog_clear_text_left_tv;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.dialog_clear_text_main_layout;
                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.dialog_clear_text_right_tv;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.dialog_clear_text_tip_tv;
                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView3 != null && (viewFindChildViewById2 = sfh.findChildViewById(rootView, (i = R.id.dialog_clear_text_vertical_divide))) != null) {
                            return new a34((LinearLayout) rootView, linearLayout, viewFindChildViewById, textView, linearLayout2, textView2, textView3, viewFindChildViewById2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static a34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static a34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_ai_voice_note_common, parent, false);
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
