package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.aichat.R;

/* JADX INFO: loaded from: classes5.dex */
public final class hv1 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final TextView c;

    private hv1(@kya RelativeLayout relativeLayout, @kya LinearLayout linearLayout, @kya TextView textView) {
        this.a = relativeLayout;
        this.b = linearLayout;
        this.c = textView;
    }

    @kya
    public static hv1 bind(@kya View view) {
        int i = R.id.item_one;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R.id.tv_name;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                return new hv1((RelativeLayout) view, linearLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static hv1 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static hv1 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.chat_item_receive_voice, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
