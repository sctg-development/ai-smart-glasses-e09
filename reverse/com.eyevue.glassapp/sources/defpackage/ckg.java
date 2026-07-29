package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ckg implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final LinearLayout c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final RelativeLayout f;

    private ckg(@kya RelativeLayout rootView, @kya LinearLayout btnHorizontalLayout, @kya LinearLayout btnVerticalLayout, @kya ImageView ivHorizontal, @kya ImageView ivVertical, @kya RelativeLayout transImgLayout) {
        this.a = rootView;
        this.b = btnHorizontalLayout;
        this.c = btnVerticalLayout;
        this.d = ivHorizontal;
        this.e = ivVertical;
        this.f = transImgLayout;
    }

    @kya
    public static ckg bind(@kya View rootView) {
        int i = R.id.btn_horizontal_layout;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.btn_vertical_layout;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.iv_horizontal;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.iv_vertical;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) rootView;
                        return new ckg(relativeLayout, linearLayout, linearLayout2, imageView, imageView2, relativeLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static ckg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ckg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_item_tool_head, parent, false);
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
