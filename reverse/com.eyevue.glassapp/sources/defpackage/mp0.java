package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.common.R;
import com.eyevue.common.widget.bottomnav.FunLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final class mp0 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    @kya
    public final FunLottieAnimationView c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private mp0(@kya LinearLayout rootView, @kya ImageView ivIcon, @kya FunLottieAnimationView lottieView, @kya TextView tvMsg, @kya TextView tvPoint, @kya TextView tvText, @kya TextView tvUnredNum) {
        this.a = rootView;
        this.b = ivIcon;
        this.c = lottieView;
        this.d = tvMsg;
        this.e = tvPoint;
        this.f = tvText;
        this.m = tvUnredNum;
    }

    @kya
    public static mp0 bind(@kya View rootView) {
        int i = R.id.iv_icon;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.lottieView;
            FunLottieAnimationView funLottieAnimationView = (FunLottieAnimationView) sfh.findChildViewById(rootView, i);
            if (funLottieAnimationView != null) {
                i = R.id.tv_msg;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_point;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tv_text;
                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_unred_num;
                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                return new mp0((LinearLayout) rootView, imageView, funLottieAnimationView, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static mp0 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static mp0 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.base_item_bottom_bar, parent, false);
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
