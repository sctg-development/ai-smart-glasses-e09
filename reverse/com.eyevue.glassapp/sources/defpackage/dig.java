package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.callvideo.R;

/* JADX INFO: loaded from: classes5.dex */
public final class dig implements qfh {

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

    private dig(@kya RelativeLayout relativeLayout, @kya ImageView imageView, @kya LinearLayout linearLayout, @kya RelativeLayout relativeLayout2, @kya TextView textView, @kya TextView textView2, @kya View view) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = linearLayout;
        this.d = relativeLayout2;
        this.e = textView;
        this.f = textView2;
        this.m = view;
    }

    @kya
    public static dig bind(@kya View view) {
        View viewFindViewById;
        int i = R.id.img_polygon;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R.id.item_ear;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
            if (linearLayout != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R.id.tv_content;
                TextView textView = (TextView) view.findViewById(i);
                if (textView != null) {
                    i = R.id.tv_translate;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null && (viewFindViewById = view.findViewById((i = R.id.view_line))) != null) {
                        return new dig(relativeLayout, imageView, linearLayout, relativeLayout, textView, textView2, viewFindViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static dig inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static dig inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.trans_call_item_right, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
