package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class n54 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    private n54(@kya LinearLayout rootView, @kya ImageView pbWaiting) {
        this.a = rootView;
        this.b = pbWaiting;
    }

    @kya
    public static n54 bind(@kya View rootView) {
        int i = R.id.pb_waiting;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            return new n54((LinearLayout) rootView, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static n54 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static n54 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_waiting, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
