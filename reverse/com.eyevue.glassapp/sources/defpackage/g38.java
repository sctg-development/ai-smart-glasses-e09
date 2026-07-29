package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class g38 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    private g38(@kya RelativeLayout rootView, @kya ImageView ivSettingSelectState, @kya TextView tvHotTip, @kya TextView tvSettingName) {
        this.a = rootView;
        this.b = ivSettingSelectState;
        this.c = tvHotTip;
        this.d = tvSettingName;
    }

    @kya
    public static g38 bind(@kya View rootView) {
        int i = R.id.iv_setting_select_state;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.tv_hot_tip;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_setting_name;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new g38((RelativeLayout) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static g38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static g38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_device_setting_list, parent, false);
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
