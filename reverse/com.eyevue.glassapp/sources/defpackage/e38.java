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
public final class e38 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private e38(@kya RelativeLayout rootView, @kya LinearLayout btnReconnect, @kya ImageView ivPoint, @kya ImageView ivReconnectAnim, @kya ImageView ivSelectBg, @kya TextView tvConnectState, @kya TextView tvDeviceName) {
        this.a = rootView;
        this.b = btnReconnect;
        this.c = ivPoint;
        this.d = ivReconnectAnim;
        this.e = ivSelectBg;
        this.f = tvConnectState;
        this.m = tvDeviceName;
    }

    @kya
    public static e38 bind(@kya View rootView) {
        int i = R.id.btn_reconnect;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.iv_point;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.iv_reconnect_anim;
                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.iv_select_bg;
                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView3 != null) {
                        i = R.id.tv_connect_state;
                        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tv_device_name;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                return new e38((RelativeLayout) rootView, linearLayout, imageView, imageView2, imageView3, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static e38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static e38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_device_history_list, parent, false);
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
