package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class dkg implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    @kya
    public final LinearLayout c;

    @kya
    public final TextView d;

    private dkg(@kya LinearLayout rootView, @kya ImageView transImg, @kya LinearLayout transImgLayout, @kya TextView transModel) {
        this.a = rootView;
        this.b = transImg;
        this.c = transImgLayout;
        this.d = transModel;
    }

    @kya
    public static dkg bind(@kya View rootView) {
        int i = R.id.trans_img;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) rootView;
            int i2 = R.id.trans_model;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i2);
            if (textView != null) {
                return new dkg(linearLayout, imageView, linearLayout, textView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static dkg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static dkg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_item_tool_head_second, parent, false);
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
