package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class f54 implements qfh {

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

    private f54(@kya FrameLayout frameLayout, @kya View view, @kya LinearLayout linearLayout, @kya TextView textView, @kya TextView textView2) {
        this.a = frameLayout;
        this.b = view;
        this.c = linearLayout;
        this.d = textView;
        this.e = textView2;
    }

    @kya
    public static f54 bind(@kya View view) {
        int i = R.id.dialog_clear_text_vertical_divide;
        View viewFindViewById = view.findViewById(i);
        if (viewFindViewById != null) {
            i = R.id.dialog_text_bottom_layout;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
            if (linearLayout != null) {
                i = R.id.tv_cancel;
                TextView textView = (TextView) view.findViewById(i);
                if (textView != null) {
                    i = R.id.tv_sure;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        return new f54((FrameLayout) view, viewFindViewById, linearLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static f54 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static f54 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_record_stop_layout, viewGroup, false);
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
