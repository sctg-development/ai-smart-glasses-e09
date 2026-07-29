package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.transphoto.R;

/* JADX INFO: loaded from: classes6.dex */
public final class j9 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final RelativeLayout e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private j9(@kya RelativeLayout relativeLayout, @kya ImageView imageView, @kya ImageView imageView2, @kya ImageView imageView3, @kya RelativeLayout relativeLayout2, @kya TextView textView, @kya TextView textView2) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = relativeLayout2;
        this.f = textView;
        this.m = textView2;
    }

    @kya
    public static j9 bind(@kya View view) {
        int i = R.id.fr_back;
        ImageView imageView = (ImageView) sfh.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.iv_copy_original;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.iv_copy_translate;
                ImageView imageView3 = (ImageView) sfh.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R.id.rl_title;
                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(view, i);
                    if (relativeLayout != null) {
                        i = R.id.tv_original;
                        TextView textView = (TextView) sfh.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.tv_translate;
                            TextView textView2 = (TextView) sfh.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new j9((RelativeLayout) view, imageView, imageView2, imageView3, relativeLayout, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static j9 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static j9 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_bilingual_trans, viewGroup, false);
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
