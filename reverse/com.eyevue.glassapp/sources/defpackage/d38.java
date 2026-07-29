package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class d38 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final CardView c;

    @kya
    public final LinearLayout d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    private d38(@kya RelativeLayout rootView, @kya ImageView imgLoadPoint, @kya CardView itemOne, @kya LinearLayout itemTwo, @kya ImageView ivImg, @kya ImageView ivSelect) {
        this.a = rootView;
        this.b = imgLoadPoint;
        this.c = itemOne;
        this.d = itemTwo;
        this.e = ivImg;
        this.f = ivSelect;
    }

    @kya
    public static d38 bind(@kya View rootView) {
        int i = R.id.img_load_point;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.item_one;
            CardView cardView = (CardView) sfh.findChildViewById(rootView, i);
            if (cardView != null) {
                i = R.id.item_two;
                LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.iv_img;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.iv_select;
                        ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView3 != null) {
                            return new d38((RelativeLayout) rootView, imageView, cardView, linearLayout, imageView2, imageView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static d38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static d38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_chat_user_imgae, parent, false);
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
