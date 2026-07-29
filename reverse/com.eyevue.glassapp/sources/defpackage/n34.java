package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class n34 implements qfh {

    @kya
    public final View C;

    @kya
    public final LinearLayout F;

    @kya
    public final TextView H;

    @kya
    public final TextView L;

    @kya
    public final CardView a;

    @kya
    public final LinearLayout b;

    @kya
    public final LinearLayout c;

    @kya
    public final View d;

    @kya
    public final LinearLayout e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private n34(@kya CardView rootView, @kya LinearLayout dialogInputTextContainerLayout, @kya LinearLayout dialogInputTextEditLayout, @kya View dialogInputTextHorizontalDivide, @kya LinearLayout dialogInputTextMainLayout, @kya TextView dialogInputTextTipTv, @kya TextView dialogInputTextTitleTv, @kya View dialogInputTextVerticalDivide, @kya LinearLayout dialogTextBottomLayout, @kya TextView dialogTextLeftTv, @kya TextView dialogTextRightTv) {
        this.a = rootView;
        this.b = dialogInputTextContainerLayout;
        this.c = dialogInputTextEditLayout;
        this.d = dialogInputTextHorizontalDivide;
        this.e = dialogInputTextMainLayout;
        this.f = dialogInputTextTipTv;
        this.m = dialogInputTextTitleTv;
        this.C = dialogInputTextVerticalDivide;
        this.F = dialogTextBottomLayout;
        this.H = dialogTextLeftTv;
        this.L = dialogTextRightTv;
    }

    @kya
    public static n34 bind(@kya View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.dialog_input_text_container_layout;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.dialog_input_text_edit_layout;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.dialog_input_text_horizontal_divide))) != null) {
                i = R.id.dialog_input_text_main_layout;
                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout3 != null) {
                    i = R.id.dialog_input_text_tip_tv;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.dialog_input_text_title_tv;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null && (viewFindChildViewById2 = sfh.findChildViewById(rootView, (i = R.id.dialog_input_text_vertical_divide))) != null) {
                            i = R.id.dialog_text_bottom_layout;
                            LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                            if (linearLayout4 != null) {
                                i = R.id.dialog_text_left_tv;
                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.dialog_text_right_tv;
                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        return new n34((CardView) rootView, linearLayout, linearLayout2, viewFindChildViewById, linearLayout3, textView, textView2, viewFindChildViewById2, linearLayout4, textView3, textView4);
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
    public static n34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static n34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_camera_permission, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public CardView getRoot() {
        return this.a;
    }
}
