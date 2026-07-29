package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.aichat.R;

/* JADX INFO: loaded from: classes5.dex */
public final class iv1 implements qfh {

    @kya
    public final LinearLayout C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final TextView L;

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    @kya
    public final LinearLayout m;

    private iv1(@kya RelativeLayout relativeLayout, @kya ImageView imageView, @kya LinearLayout linearLayout, @kya LinearLayout linearLayout2, @kya ImageView imageView2, @kya ImageView imageView3, @kya LinearLayout linearLayout3, @kya LinearLayout linearLayout4, @kya TextView textView, @kya TextView textView2, @kya TextView textView3) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = linearLayout;
        this.d = linearLayout2;
        this.e = imageView2;
        this.f = imageView3;
        this.m = linearLayout3;
        this.C = linearLayout4;
        this.F = textView;
        this.H = textView2;
        this.L = textView3;
    }

    @kya
    public static iv1 bind(@kya View view) {
        int i = R.id.iv_select;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R.id.ll_deep_seek;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
            if (linearLayout != null) {
                i = R.id.ll_item_ai;
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                if (linearLayout2 != null) {
                    i = R.id.receive_img_voice;
                    ImageView imageView2 = (ImageView) view.findViewById(i);
                    if (imageView2 != null) {
                        i = R.id.receive_img_voice_btn;
                        ImageView imageView3 = (ImageView) view.findViewById(i);
                        if (imageView3 != null) {
                            i = R.id.receive_item_bottom;
                            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                            if (linearLayout3 != null) {
                                i = R.id.receive_item_one;
                                LinearLayout linearLayout4 = (LinearLayout) view.findViewById(i);
                                if (linearLayout4 != null) {
                                    i = R.id.receive_tv_name1;
                                    TextView textView = (TextView) view.findViewById(i);
                                    if (textView != null) {
                                        i = R.id.receive_tv_name2;
                                        TextView textView2 = (TextView) view.findViewById(i);
                                        if (textView2 != null) {
                                            i = R.id.translate_text;
                                            TextView textView3 = (TextView) view.findViewById(i);
                                            if (textView3 != null) {
                                                return new iv1((RelativeLayout) view, imageView, linearLayout, linearLayout2, imageView2, imageView3, linearLayout3, linearLayout4, textView, textView2, textView3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static iv1 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static iv1 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.chat_item_two, viewGroup, false);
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
