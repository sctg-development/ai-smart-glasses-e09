package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ed implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    private ed(@kya RelativeLayout rootView, @kya ImageView splashName) {
        this.a = rootView;
        this.b = splashName;
    }

    @kya
    public static ed bind(@kya View rootView) {
        int i = R.id.splash_name;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            return new ed((RelativeLayout) rootView, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static ed inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ed inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_splash, parent, false);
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
