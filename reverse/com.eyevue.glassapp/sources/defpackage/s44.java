package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class s44 implements qfh {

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

    @kya
    public final TextView f;

    private s44(@kya FrameLayout frameLayout, @kya View view, @kya LinearLayout linearLayout, @kya TextView textView, @kya TextView textView2, @kya TextView textView3) {
        this.a = frameLayout;
        this.b = view;
        this.c = linearLayout;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
    }

    @kya
    public static s44 bind(@kya View view) {
        int i = R.id.dialog_clear_text_vertical_divide;
        View viewFindViewById = view.findViewById(i);
        if (viewFindViewById != null) {
            i = R.id.dialog_text_bottom_layout;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
            if (linearLayout != null) {
                i = R.id.tv_cancel;
                TextView textView = (TextView) view.findViewById(i);
                if (textView != null) {
                    i = R.id.tv_record_title;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        i = R.id.tv_sure;
                        TextView textView3 = (TextView) view.findViewById(i);
                        if (textView3 != null) {
                            return new s44((FrameLayout) view, viewFindViewById, linearLayout, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static s44 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static s44 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_record2_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public FrameLayout getRoot() {
        return this.a;
    }
}
