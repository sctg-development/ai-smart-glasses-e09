package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class u44 implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final TextView b;

    private u44(@kya FrameLayout frameLayout, @kya TextView textView) {
        this.a = frameLayout;
        this.b = textView;
    }

    @kya
    public static u44 bind(@kya View view) {
        int i = R.id.tv_sure;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            return new u44((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static u44 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static u44 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_record_hint_layout, viewGroup, false);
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
