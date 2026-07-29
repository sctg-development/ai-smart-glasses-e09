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
public final class gjg implements qfh {

    @kya
    public final TextView C;

    @kya
    public final ImageView F;

    @kya
    public final ImageView H;

    @kya
    public final LinearLayout L;

    @kya
    public final RelativeLayout M;

    @kya
    public final TextView N;

    @kya
    public final View Q;

    @kya
    public final RelativeLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final LinearLayout e;

    @kya
    public final ImageView f;

    @kya
    public final TextView m;

    private gjg(@kya RelativeLayout rootView, @kya LinearLayout hearLayout, @kya ImageView imgPhone, @kya ImageView imgPolygon, @kya LinearLayout itemOne, @kya ImageView ivSelect, @kya TextView phoneTransValue, @kya TextView phoneValue, @kya ImageView receiveImgVoice, @kya ImageView receiveImgVoiceBtn, @kya LinearLayout receiveItemBottom, @kya RelativeLayout rootLayout, @kya TextView translateText, @kya View viewLine) {
        this.a = rootView;
        this.b = hearLayout;
        this.c = imgPhone;
        this.d = imgPolygon;
        this.e = itemOne;
        this.f = ivSelect;
        this.m = phoneTransValue;
        this.C = phoneValue;
        this.F = receiveImgVoice;
        this.H = receiveImgVoiceBtn;
        this.L = receiveItemBottom;
        this.M = rootLayout;
        this.N = translateText;
        this.Q = viewLine;
    }

    @kya
    public static gjg bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.hear_layout;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.img_phone;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.img_polygon;
                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.item_one;
                    LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout2 != null) {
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
                                            LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout3 != null) {
                                                RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                                i = R.id.translate_text;
                                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView3 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_line))) != null) {
                                                    return new gjg(relativeLayout, linearLayout, imageView, imageView2, linearLayout2, imageView3, textView, textView2, imageView4, imageView5, linearLayout3, relativeLayout, textView3, viewFindChildViewById);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static gjg inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static gjg inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.trans_freely_item_left, parent, false);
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
