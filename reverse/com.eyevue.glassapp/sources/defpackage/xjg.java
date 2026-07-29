package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class xjg implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final ImageView F;

    @kya
    public final LinearLayout H;

    @kya
    public final RelativeLayout L;

    @kya
    public final TextView M;

    @kya
    public final View N;

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final LinearLayout d;

    @kya
    public final ImageView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private xjg(@kya RelativeLayout rootView, @kya ImageView imgPhone, @kya ImageView imgPolygon, @kya LinearLayout itemOne, @kya ImageView ivSelect, @kya TextView phoneTransValue, @kya TextView phoneValue, @kya ImageView receiveImgVoice, @kya ImageView receiveImgVoiceBtn, @kya LinearLayout receiveItemBottom, @kya RelativeLayout rootLayout, @kya TextView translateText, @kya View viewLine) {
        this.a = rootView;
        this.b = imgPhone;
        this.c = imgPolygon;
        this.d = itemOne;
        this.e = ivSelect;
        this.f = phoneTransValue;
        this.m = phoneValue;
        this.C = receiveImgVoice;
        this.F = receiveImgVoiceBtn;
        this.H = receiveItemBottom;
        this.L = rootLayout;
        this.M = translateText;
        this.N = viewLine;
    }

    @kya
    public static xjg bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.img_phone;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.img_polygon;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.item_one;
                LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.iv_select;
                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView3 != null) {
                        i = R.id.phone_trans_value;
                        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.phone_value;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.receive_img_voice;
                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView4 != null) {
                                    i = R.id.receive_img_voice_btn;
                                    ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView5 != null) {
                                        i = R.id.receive_item_bottom;
                                        LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout2 != null) {
                                            RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                            i = R.id.translate_text;
                                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView3 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_line))) != null) {
                                                return new xjg(relativeLayout, imageView, imageView2, linearLayout, imageView3, textView, textView2, imageView4, imageView5, linearLayout2, relativeLayout, textView3, viewFindChildViewById);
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
    public static xjg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static xjg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_item_left_facetoface, parent, false);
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
