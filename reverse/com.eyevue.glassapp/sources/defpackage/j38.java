package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class j38 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    @kya
    public final LinearLayout c;

    @kya
    public final RelativeLayout d;

    @kya
    public final TextView e;

    private j38(@kya LinearLayout rootView, @kya ImageView ivYuantu, @kya LinearLayout llYuantu, @kya RelativeLayout rlYuantuCheck, @kya TextView tvYuantuCheck) {
        this.a = rootView;
        this.b = ivYuantu;
        this.c = llYuantu;
        this.d = rlYuantuCheck;
        this.e = tvYuantuCheck;
    }

    @kya
    public static j38 bind(@kya View rootView) {
        int i = R.id.iv_yuantu;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ll_yuantu;
            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.rl_yuantu_check;
                RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                if (relativeLayout != null) {
                    i = R.id.tv_yuantu_check;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        return new j38((LinearLayout) rootView, imageView, linearLayout, relativeLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static j38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static j38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_image_stylefilter, parent, false);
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
