package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ui8 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final RelativeLayout c;

    private ui8(@kya RelativeLayout rootView, @kya ImageView floatingIcon, @kya RelativeLayout layoutFloating) {
        this.a = rootView;
        this.b = floatingIcon;
        this.c = layoutFloating;
    }

    @kya
    public static ui8 bind(@kya View rootView) {
        int i = R.id.floating_icon;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) rootView;
        return new ui8(relativeLayout, imageView, relativeLayout);
    }

    @kya
    public static ui8 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ui8 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_floating_view, parent, false);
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
