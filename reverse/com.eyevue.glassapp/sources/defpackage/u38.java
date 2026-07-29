package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.watchfun.transphoto.R;

/* JADX INFO: loaded from: classes6.dex */
public final class u38 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final TextView b;

    private u38(@kya LinearLayout linearLayout, @kya TextView textView) {
        this.a = linearLayout;
        this.b = textView;
    }

    @kya
    public static u38 bind(@kya View view) {
        int i = R.id.tv_language;
        TextView textView = (TextView) sfh.findChildViewById(view, i);
        if (textView != null) {
            return new u38((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static u38 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static u38 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_photo_language, viewGroup, false);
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
