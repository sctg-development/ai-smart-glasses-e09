package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class sce implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    private sce(@kya RelativeLayout rootView, @kya ImageView checkbox, @kya TextView title, @kya TextView titleTip) {
        this.a = rootView;
        this.b = checkbox;
        this.c = title;
        this.d = titleTip;
    }

    @kya
    public static sce bind(@kya View rootView) {
        int i = R.id.checkbox;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.title;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.title_tip;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new sce((RelativeLayout) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static sce inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static sce inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.select_language_list_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
