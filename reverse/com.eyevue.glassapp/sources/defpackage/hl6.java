package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class hl6 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    @kya
    public final ImageView c;

    private hl6(@kya RelativeLayout rootView, @kya TextView btnFirstAddDevice, @kya ImageView ivAddAnim) {
        this.a = rootView;
        this.b = btnFirstAddDevice;
        this.c = ivAddAnim;
    }

    @kya
    public static hl6 bind(@kya View rootView) {
        int i = R.id.btn_first_add_device;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.iv_add_anim;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                return new hl6((RelativeLayout) rootView, textView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static hl6 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static hl6 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.frgament_eyevue_none, parent, false);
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
