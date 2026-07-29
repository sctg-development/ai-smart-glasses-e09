package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class n44 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final View F;

    @kya
    public final TextView H;

    @kya
    public final LinearLayout L;

    @kya
    public final LinearLayout a;

    @kya
    public final TextView b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final View e;

    @kya
    public final LinearLayout f;

    @kya
    public final TextView m;

    private n44(@kya LinearLayout linearLayout, @kya TextView textView, @kya LinearLayout linearLayout2, @kya LinearLayout linearLayout3, @kya View view, @kya LinearLayout linearLayout4, @kya TextView textView2, @kya TextView textView3, @kya View view2, @kya TextView textView4, @kya LinearLayout linearLayout5) {
        this.a = linearLayout;
        this.b = textView;
        this.c = linearLayout2;
        this.d = linearLayout3;
        this.e = view;
        this.f = linearLayout4;
        this.m = textView2;
        this.C = textView3;
        this.F = view2;
        this.H = textView4;
        this.L = linearLayout5;
    }

    @kya
    public static n44 bind(@kya View view) {
        View viewFindViewById;
        View viewFindViewById2;
        int i = R.id.dialog_allow_text_right_tv;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R.id.dialog_clear_text_container_layout;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
            if (linearLayout != null) {
                i = R.id.dialog_clear_text_edit_layout;
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                if (linearLayout2 != null && (viewFindViewById = view.findViewById((i = R.id.dialog_clear_text_horizontal_divide))) != null) {
                    i = R.id.dialog_clear_text_main_layout;
                    LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                    if (linearLayout3 != null) {
                        i = R.id.dialog_clear_text_tip_tv;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            i = R.id.dialog_clear_text_title_tv;
                            TextView textView3 = (TextView) view.findViewById(i);
                            if (textView3 != null && (viewFindViewById2 = view.findViewById((i = R.id.dialog_clear_text_vertical_divide))) != null) {
                                i = R.id.dialog_refuse_text_left_tv;
                                TextView textView4 = (TextView) view.findViewById(i);
                                if (textView4 != null) {
                                    i = R.id.dialog_text_bottom_layout;
                                    LinearLayout linearLayout4 = (LinearLayout) view.findViewById(i);
                                    if (linearLayout4 != null) {
                                        return new n44((LinearLayout) view, textView, linearLayout, linearLayout2, viewFindViewById, linearLayout3, textView2, textView3, viewFindViewById2, textView4, linearLayout4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static n44 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static n44 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_permission_explanation2, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
