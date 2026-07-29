package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class z24 implements qfh {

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

    private z24(@kya LinearLayout linearLayout, @kya LinearLayout linearLayout2, @kya View view, @kya TextView textView, @kya LinearLayout linearLayout3, @kya TextView textView2, @kya TextView textView3, @kya View view2) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = view;
        this.d = textView;
        this.e = linearLayout3;
        this.f = textView2;
        this.m = textView3;
        this.C = view2;
    }

    @kya
    public static z24 bind(@kya View view) {
        View viewFindViewById;
        View viewFindViewById2;
        int i = R.id.dialog_clear_text_bottom_layout;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null && (viewFindViewById = view.findViewById((i = R.id.dialog_clear_text_horizontal_divide))) != null) {
            i = R.id.dialog_clear_text_left_tv;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R.id.dialog_clear_text_main_layout;
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                if (linearLayout2 != null) {
                    i = R.id.dialog_clear_text_right_tv;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        i = R.id.dialog_clear_text_tip_tv;
                        TextView textView3 = (TextView) view.findViewById(i);
                        if (textView3 != null && (viewFindViewById2 = view.findViewById((i = R.id.dialog_clear_text_vertical_divide))) != null) {
                            return new z24((LinearLayout) view, linearLayout, viewFindViewById, textView, linearLayout2, textView2, textView3, viewFindViewById2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static z24 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static z24 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_ai_voice_note_common, viewGroup, false);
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
