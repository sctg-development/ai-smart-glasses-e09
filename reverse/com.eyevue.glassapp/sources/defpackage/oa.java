package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class oa implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ToolBar c;

    private oa(@kya LinearLayout rootView, @kya ImageView ivImg, @kya ToolBar toolbar) {
        this.a = rootView;
        this.b = ivImg;
        this.c = toolbar;
    }

    @kya
    public static oa bind(@kya View rootView) {
        int i = R.id.iv_img;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.toolbar;
            ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
            if (toolBar != null) {
                return new oa((LinearLayout) rootView, imageView, toolBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static oa inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static oa inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_phone_detail, parent, false);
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
