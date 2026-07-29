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
public final class jv1 implements qfh {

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

    private jv1(@kya RelativeLayout rootView, @kya ImageView ivSelect, @kya LinearLayout llDeepSeek, @kya LinearLayout llItemAi, @kya ImageView receiveImgVoice, @kya ImageView receiveImgVoiceBtn, @kya LinearLayout receiveItemBottom, @kya LinearLayout receiveItemOne, @kya TextView receiveTvName1, @kya TextView receiveTvName2, @kya TextView translateText) {
        this.a = rootView;
        this.b = ivSelect;
        this.c = llDeepSeek;
        this.d = llItemAi;
        this.e = receiveImgVoice;
        this.f = receiveImgVoiceBtn;
        this.m = receiveItemBottom;
        this.C = receiveItemOne;
        this.F = receiveTvName1;
        this.H = receiveTvName2;
        this.L = translateText;
    }

    @kya
    public static jv1 bind(@kya View rootView) {
        int i = R.id.iv_select;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ll_deep_seek;
            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.ll_item_ai;
                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.receive_img_voice;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.receive_img_voice_btn;
                        ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView3 != null) {
                            i = R.id.receive_item_bottom;
                            LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                            if (linearLayout3 != null) {
                                i = R.id.receive_item_one;
                                LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                if (linearLayout4 != null) {
                                    i = R.id.receive_tv_name1;
                                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.receive_tv_name2;
                                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.translate_text;
                                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                return new jv1((RelativeLayout) rootView, imageView, linearLayout, linearLayout2, imageView2, imageView3, linearLayout3, linearLayout4, textView, textView2, textView3);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static jv1 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static jv1 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.chat_item_two, parent, false);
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
