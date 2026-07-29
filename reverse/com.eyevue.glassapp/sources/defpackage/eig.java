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
public final class eig implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final LinearLayout c;

    @kya
    public final RelativeLayout d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final View m;

    private eig(@kya RelativeLayout rootView, @kya ImageView imgPolygon, @kya LinearLayout itemEar, @kya RelativeLayout rootLayout, @kya TextView tvContent, @kya TextView tvTranslate, @kya View viewLine) {
        this.a = rootView;
        this.b = imgPolygon;
        this.c = itemEar;
        this.d = rootLayout;
        this.e = tvContent;
        this.f = tvTranslate;
        this.m = viewLine;
    }

    @kya
    public static eig bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.img_polygon;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.item_ear;
            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout != null) {
                RelativeLayout relativeLayout = (RelativeLayout) rootView;
                i = R.id.tv_content;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_translate;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_line))) != null) {
                        return new eig(relativeLayout, imageView, linearLayout, relativeLayout, textView, textView2, viewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static eig inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static eig inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_call_item_right, parent, false);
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
